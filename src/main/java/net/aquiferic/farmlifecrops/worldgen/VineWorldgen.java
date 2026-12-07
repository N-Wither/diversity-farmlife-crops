package net.aquiferic.farmlifecrops.worldgen;

import com.mojang.serialization.MapCodec;
import java.util.ArrayList;
import java.util.List;
import net.aquiferic.farmlifecrops.FarmLifeCrops;
import net.minecraft.core.Holder;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.treedecorators.TreeDecoratorType;
import net.neoforged.bus.api.EventPriority;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.event.level.BlockGrowFeatureEvent;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

@EventBusSubscriber(modid = FarmLifeCrops.MODID)
public final class VineWorldgen {
    private static final DeferredRegister<MapCodec<? extends Feature>> FEATURES =
            DeferredRegister.create(Registries.FEATURE_TYPE, FarmLifeCrops.MODID);
    private static final DeferredRegister<TreeDecoratorType<?>> DECORATORS =
            DeferredRegister.create(Registries.TREE_DECORATOR_TYPE, FarmLifeCrops.MODID);
    private static final List<WildVineCrop> JUNGLE_CROPS = List.of(WildVineCrop.VANILLA, WildVineCrop.PASSION_FRUIT);
    private static final List<WildVineCrop> OAK_CROPS = List.of(WildVineCrop.GRAPE, WildVineCrop.KIWIFRUIT);

    static final DeferredHolder<TreeDecoratorType<?>, TreeDecoratorType<SaplingVineDecorator>> SAPLING_VINES =
            DECORATORS.register("sapling_vine", () -> new TreeDecoratorType<>(SaplingVineDecorator.CODEC));

    private VineWorldgen() {
    }

    public static void register(IEventBus bus) {
        FEATURES.register("wild_vine", () -> WildVineFeature.CODEC);
        FEATURES.register("wild_dragon_fruit", () -> WildDragonFruitFeature.CODEC);
        FEATURES.register(bus);
        DECORATORS.register(bus);
    }

    @SubscribeEvent(priority = EventPriority.LOWEST)
    public static void onTreeGrowth(BlockGrowFeatureEvent event) {
        var feature = event.getFeature();
        if (feature == null || !(feature.value() instanceof TreeFeature tree)) {
            return;
        }

        var level = event.getLevel();
        var pos = event.getPos();
        var sapling = level.getBlockState(pos);
        List<WildVineCrop> crops;
        if (sapling.is(Blocks.JUNGLE_SAPLING)) {
            crops = JUNGLE_CROPS;
        } else if (sapling.is(Blocks.OAK_SAPLING)) {
            crops = OAK_CROPS;
        } else {
            return;
        }

        var enabled = crops.stream().filter(crop -> crop.chances().sapling().get() > 0.0).toList();
        if (enabled.isEmpty() || !level.findBlocksIn(pos.offset(-2, -1, -2), pos.offset(2, 1, 2))
                .filterState(state -> state.is(BlockTags.FLOWERS)).anyMatched()) {
            return;
        }

        var decorators = new ArrayList<>(tree.decorators());
        enabled.forEach(crop -> decorators.add(new SaplingVineDecorator(crop)));
        event.setFeature(Holder.direct(new TreeFeature(tree.trunkProvider(), tree.trunkPlacer(),
                tree.foliageProvider(), tree.foliagePlacer(), tree.rootPlacer(), tree.minimumSize(),
                List.copyOf(decorators), tree.ignoreVines(), tree.belowTrunkProvider())));
    }
}
