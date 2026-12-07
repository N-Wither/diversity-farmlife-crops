package net.aquiferic.farmlifecrops.registry;

import net.aquiferic.diversitycore.util.QS;
import net.aquiferic.farmlifecrops.FarmLifeCrops;
import net.aquiferic.farmlifecrops.content.block.GrapeTrellisBlock;
import net.minecraft.core.component.DataComponents;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.RotatedPillarBlock;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.properties.NoteBlockInstrument;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredItem;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class ModBlocks {
    private static final DeferredRegister.Blocks BLOCKS = DeferredRegister.createBlocks(FarmLifeCrops.MODID);
    private static final DeferredRegister.Items ITEMS = DeferredRegister.createItems(FarmLifeCrops.MODID);

    public static final DeferredBlock<GrapeTrellisBlock> GRAPE_TRELLIS = BLOCKS.registerBlock(
            "grape_trellis", GrapeTrellisBlock::new,
            () -> BlockBehaviour.Properties.of().mapColor(MapColor.WOOD).instrument(NoteBlockInstrument.BASS)
                    .strength(2.0F).sound(SoundType.WOOD).noOcclusion().ignitedByLava());
    public static final DeferredItem<BlockItem> GRAPE_TRELLIS_ITEM = ITEMS.registerSimpleBlockItem(GRAPE_TRELLIS, prop -> prop.component(DataComponents.COOKING_FUEL, QS.cf(300)));
    public static final DeferredBlock<RotatedPillarBlock> BANANA_STEM = BLOCKS.registerBlock("banana_stem", RotatedPillarBlock::new, () -> BlockBehaviour.Properties.ofFullCopy(Blocks.JUNGLE_LOG).mapColor(MapColor.PLANT));
    public static final DeferredItem<BlockItem> BANANA_STEM_ITEM = ITEMS.registerSimpleBlockItem(BANANA_STEM);

    private ModBlocks() {
    }

    static void register(IEventBus bus) {
        BLOCKS.register(bus);
        ITEMS.register(bus);
    }
}
