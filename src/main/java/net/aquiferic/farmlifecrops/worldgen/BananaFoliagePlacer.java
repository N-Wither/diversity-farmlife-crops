package net.aquiferic.farmlifecrops.worldgen;

import com.mojang.serialization.MapCodec;
import net.aquiferic.farmlifecrops.FarmLifeCrops;
import net.minecraft.core.Direction;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.RandomSource;
import net.minecraft.util.valueproviders.ConstantInt;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.levelgen.feature.TreeFeature;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacer;
import net.minecraft.world.level.levelgen.feature.foliageplacers.FoliagePlacerType;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class BananaFoliagePlacer extends FoliagePlacer {
    private static final int FROND_LENGTH = 3;
    private static final DeferredRegister<FoliagePlacerType<?>> TYPES =
            DeferredRegister.create(Registries.FOLIAGE_PLACER_TYPE, FarmLifeCrops.MODID);
    private static final DeferredHolder<FoliagePlacerType<?>, FoliagePlacerType<BananaFoliagePlacer>> TYPE =
            TYPES.register("banana", () -> new FoliagePlacerType<>(MapCodec.unit(BananaFoliagePlacer::new)));

    public BananaFoliagePlacer() {
        super(ConstantInt.of(FROND_LENGTH), ConstantInt.of(0));
    }

    public static void register(IEventBus bus) {
        TYPES.register(bus);
    }

    @Override
    protected FoliagePlacerType<?> type() {
        return TYPE.get();
    }

    @Override
    protected void createFoliage(WorldGenLevel level, FoliageSetter leaves, RandomSource random, TreeFeature tree,
            int trunkHeight, FoliageAttachment attachment, int foliageHeight, int radius, int offset) {
        var crown = attachment.pos();
        if (tryPlaceLeaf(level, leaves, random, tree, crown)) {
            tryPlaceLeaf(level, leaves, random, tree, crown.above());
        }
        for (var direction : Direction.Plane.HORIZONTAL) {
            // The inner leaf below each frond touches the top of the stem.
            tryPlaceLeaf(level, leaves, random, tree, crown.relative(direction).below());
            for (int distance = 1; distance <= FROND_LENGTH; distance++) {
                var leaf = crown.relative(direction, distance);
                if (!tryPlaceLeaf(level, leaves, random, tree, leaf)) break;
                if (distance == 1) tryPlaceLeaf(level, leaves, random, tree, leaf.above());
                if (distance == FROND_LENGTH) tryPlaceLeaf(level, leaves, random, tree, leaf.below());
            }
        }
        for (var direction : Direction.Plane.HORIZONTAL) {
            var next = direction.getClockWise();
            if (!leaves.isSet(crown.relative(direction)) && !leaves.isSet(crown.relative(next))) continue;

            // Fill the inner shoulders while leaving the ends of the fronds narrow.
            var corner = crown.relative(direction).relative(next);
            if (tryPlaceLeaf(level, leaves, random, tree, corner)) {
                tryPlaceLeaf(level, leaves, random, tree, corner.relative(direction));
                tryPlaceLeaf(level, leaves, random, tree, corner.relative(next));
            }
        }
    }

    @Override
    public int foliageHeight(RandomSource random, int trunkHeight, TreeFeature tree) {
        return 1;
    }

    @Override
    protected boolean shouldSkipLocation(RandomSource random, int x, int y, int z, int radius, boolean doubleTrunk) {
        return false;
    }
}
