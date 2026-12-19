package net.aquiferic.farmlifecrops.mixin;

import net.aquiferic.farmlifecrops.worldgen.FieldCrops;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.context.BlockPlaceContext;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;

@Mixin(BlockItem.class)
abstract class BlockItemMixin {
    @Inject(method = "canPlace", at = @At("HEAD"), cancellable = true)
    private void preventGrassPlanting(BlockPlaceContext context, BlockState state, CallbackInfoReturnable<Boolean> result) {
        if (FieldCrops.contains(state) && context.getLevel().getBlockState(context.getClickedPos().below()).is(Blocks.GRASS_BLOCK)) {
            result.setReturnValue(false);
        }
    }
}
