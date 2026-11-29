package net.aquiferic.farmlifecrops.content.block;

import net.aquiferic.farmlifecrops.FarmLifeCrops;
import net.aquiferic.farmlifecrops.registry.ModBlocks;
import net.aquiferic.farmlifecrops.registry.ModCrops;
import net.aquiferic.farmlifecrops.registry.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.core.component.DataComponents;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.util.RandomSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.item.context.UseOnContext;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.ScheduledTickAccess;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.HorizontalDirectionalBlock;
import net.minecraft.world.level.block.SimpleWaterloggedBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.StateDefinition;
import net.minecraft.world.level.block.state.pattern.BlockInWorld;
import net.minecraft.world.level.block.state.properties.BlockStateProperties;
import net.minecraft.world.level.block.state.properties.BooleanProperty;
import net.minecraft.world.level.material.FluidState;
import net.minecraft.world.level.material.Fluids;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;
import net.minecraft.world.ticks.ScheduledTick;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.common.ItemAbilities;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.neoforge.event.EventHooks;
import net.neoforged.neoforge.event.entity.player.PlayerInteractEvent;
import net.neoforged.neoforge.event.level.ChunkEvent;
import net.neoforged.neoforge.event.level.block.BreakBlockEvent;

@EventBusSubscriber(modid = FarmLifeCrops.MODID)
public final class GrapeTrellisBlock extends HorizontalDirectionalBlock implements SimpleWaterloggedBlock {
    public static final BooleanProperty ATTACHED = BlockStateProperties.ATTACHED;
    private static final VoxelShape SHAPE = Block.column(16.0, 0.0, 7.0);

    public GrapeTrellisBlock(Properties properties) {
        super(properties);
        registerDefaultState(defaultBlockState().setValue(FACING, Direction.NORTH)
                .setValue(ATTACHED, false)
                .setValue(BlockStateProperties.WATERLOGGED, false));
    }

    @Override
    public BlockState getStateForPlacement(BlockPlaceContext context) {
        return updateAttachment(defaultBlockState().setValue(FACING, context.getHorizontalDirection()),
                context.getLevel(), context.getClickedPos())
                .setValue(BlockStateProperties.WATERLOGGED,
                        context.getLevel().getFluidState(context.getClickedPos()).is(Fluids.WATER));
    }

    @Override
    protected void createBlockStateDefinition(StateDefinition.Builder<Block, BlockState> builder) {
        builder.add(FACING, BlockStateProperties.WATERLOGGED, ATTACHED);
    }

    @Override
    protected VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    protected FluidState getFluidState(BlockState state) {
        return state.getValue(BlockStateProperties.WATERLOGGED)
                ? Fluids.WATER.getSource(false) : super.getFluidState(state);
    }

    @Override
    protected BlockState updateShape(BlockState state, LevelReader level, ScheduledTickAccess ticks, BlockPos pos,
            Direction direction, BlockPos neighbour, BlockState neighbourState, RandomSource random) {
        if (state.getValue(BlockStateProperties.WATERLOGGED)) {
            ticks.scheduleTick(pos, Fluids.WATER, Fluids.WATER.getTickDelay(level));
        }
        if (direction == Direction.DOWN) {
            state = state.setValue(ATTACHED, neighbourState.is(ModTags.GRAPE_VINES));
        }
        return super.updateShape(state, level, ticks, pos, direction, neighbour, neighbourState, random);
    }

    @Override
    protected void onPlace(BlockState state, Level level, BlockPos pos, BlockState oldState, boolean movedByPiston) {
        super.onPlace(state, level, pos, oldState, movedByPiston);
        if (level instanceof ServerLevel server && !oldState.is(this) && updateAttachment(state, level, pos) != state) {
            server.scheduleTick(pos, this, 1);
        }
    }

    @Override
    protected void tick(BlockState state, ServerLevel level, BlockPos pos, RandomSource random) {
        var updated = updateAttachment(state, level, pos);
        if (updated != state) {
            level.setBlock(pos, updated, Block.UPDATE_CLIENTS);
        }
    }

    private static BlockState updateAttachment(BlockState state, BlockGetter level, BlockPos pos) {
        return state.setValue(ATTACHED, level.getBlockState(pos.below()).is(ModTags.GRAPE_VINES));
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void useTrellis(PlayerInteractEvent.RightClickBlock event) {
        var player = event.getEntity();
        var level = event.getLevel();
        var stack = event.getItemStack();
        boolean shears = stack.canPerformAction(ItemAbilities.SHEARS_HARVEST) || stack.canPerformAction(ItemAbilities.SHEARS_DIG);
        if (player.isSpectator() || (!shears && !stack.is(ModTags.GRAPES)) || player.getCooldowns().isOnCooldown(stack)
                || event.getUseBlock().isFalse() || event.getUseItem().isFalse()
                || !level.getBlockState(event.getPos()).is(ModBlocks.GRAPE_TRELLIS.get())) {
            return;
        }

        var target = event.getPos().below();
        if (shears) {
            var vine = level.getBlockState(target);
            if (!vine.is(ModTags.GRAPE_VINES)) return;
            event.setCanceled(true);
            boolean cut = level.isClientSide() || level instanceof ServerLevel server
                    && cutVine(server, player, event.getHand(), stack, target, vine);
            event.setCancellationResult(cut ? InteractionResult.SUCCESS_SERVER : InteractionResult.FAIL);
            return;
        }

        // Cancel the original hit so a blocked placement cannot fall back to using the held item.
        event.setCanceled(true);
        event.setCancellationResult(InteractionResult.FAIL);
        if (level.isOutsideBuildHeight(target)) return;

        // Keep the synthetic stack from firing the item-break event for the wrong item.
        var plantingStack = stack.transmuteCopy(ModCrops.GRAPE_VINES.berry(), Math.max(2, stack.getCount()));
        plantingStack.remove(DataComponents.CONSUMABLE);
        var context = new UseOnContext(level, player, event.getHand(), plantingStack,
                event.getHitVec().withDirection(Direction.DOWN));
        if (!new BlockPlaceContext(context).canPlace()) return;

        if (level.isClientSide()) {
            event.setCancellationResult(InteractionResult.SUCCESS_SERVER);
        } else if (level.mayInteract(player, target) && plantingStack.useOn(context).consumesAction()) {
            var lastItem = stack.getCount() == 1 && !player.hasInfiniteMaterials() ? stack.copy() : ItemStack.EMPTY;
            stack.consume(1, player);
            if (stack.isEmpty() && !lastItem.isEmpty()) {
                EventHooks.onPlayerDestroyItem(player, lastItem, event.getHand());
            }
            event.setCancellationResult(InteractionResult.SUCCESS_SERVER);
        }
    }

    private static boolean cutVine(ServerLevel level, Player player, InteractionHand hand, ItemStack shears,
            BlockPos pos, BlockState vine) {
        if (!level.mayInteract(player, pos) || !shears.canDestroyBlock(vine, level, pos, player)
                || (!player.getAbilities().mayBuild && !shears.canBreakBlockInAdventureMode(new BlockInWorld(level, pos, false)))
                || NeoForge.EVENT_BUS.post(new BreakBlockEvent(level, pos, vine, player)).isCanceled()
                || level.getBlockState(pos) != vine) {
            return false;
        }
        var blockEntity = level.getBlockEntity(pos);
        if (!level.destroyBlock(pos, false, player)) return false;
        if (!player.preventsBlockDrops()) {
            Block.dropResources(vine, level, pos, blockEntity, player, shears);
        }
        shears.hurtAndBreak(1, player, hand);
        return true;
    }

    /** Updates trellises saved before they had an attached state, once their chunk can tick. */
    @SubscribeEvent
    public static void refreshLoadedTrellises(ChunkEvent.Load event) {
        if (event.getLevel() instanceof ServerLevel level) {
            var chunk = event.getChunk();
            var trellis = ModBlocks.GRAPE_TRELLIS.get();
            chunk.findBlocks(state -> state.is(trellis), (pos, state) -> {
                if (updateAttachment(state, chunk, pos) != state) {
                    // The chunk is still loading, so schedule on its own tick container.
                    chunk.getBlockTicks().schedule(new ScheduledTick<>(trellis, pos, level.getGameTime() + 1,
                            level.nextSubTickCount()));
                }
            });
        }
    }
}
