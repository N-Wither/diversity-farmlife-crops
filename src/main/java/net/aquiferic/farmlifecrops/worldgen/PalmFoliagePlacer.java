package net.aquiferic.farmlifecrops.worldgen;

import com.mojang.serialization.MapCodec;
import net.aquiferic.farmlifecrops.FarmLifeCrops;
import net.minecraft.core.BlockPos;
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

public final class PalmFoliagePlacer extends FoliagePlacer {
    private static final int FROND_LENGTH = 3;
    private static final int TIP_DROP = 2;
    private static final DeferredRegister<FoliagePlacerType<?>> TYPES =
            DeferredRegister.create(Registries.FOLIAGE_PLACER_TYPE, FarmLifeCrops.MODID);
    private static final DeferredHolder<FoliagePlacerType<?>, FoliagePlacerType<PalmFoliagePlacer>> TYPE =
            TYPES.register("palm", () -> new FoliagePlacerType<>(MapCodec.unit(PalmFoliagePlacer::new)));

    public PalmFoliagePlacer() {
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
            var inner = crown.relative(direction);
            // This collar supplies the four positions for the fruit decorator.
            tryPlaceLeaf(level, leaves, random, tree, inner.below());
            for (int distance = 1; distance <= FROND_LENGTH; distance++) {
                var leaf = crown.relative(direction, distance);
                if (!tryPlaceLeaf(level, leaves, random, tree, leaf)) break;
                if (distance == 1) tryPlaceLeaf(level, leaves, random, tree, leaf.above());
                if (distance == FROND_LENGTH) placeTip(level, leaves, random, tree, leaf);
            }
        }
        for (var direction : Direction.Plane.HORIZONTAL) {
            var next = direction.getClockWise();
            if (!leaves.isSet(crown.relative(direction)) && !leaves.isSet(crown.relative(next))) continue;

            var corner = crown.relative(direction).relative(next);
            var bridge = corner.relative(direction);
            var tip = bridge.relative(next);
            // Offset leaves meet at corners unless bridged. Run a second connection below the frond
            // so even the lowest tip remains within vanilla's leaf-to-trunk distance limit.
            if (tryPlaceLeaf(level, leaves, random, tree, corner)
                    && tryPlaceLeaf(level, leaves, random, tree, bridge)
                    && tryPlaceLeaf(level, leaves, random, tree, tip)) {
                tryPlaceLeaf(level, leaves, random, tree, corner.below());
                tryPlaceLeaf(level, leaves, random, tree, bridge.below());
                placeTip(level, leaves, random, tree, tip);
            }
        }
    }

    private static void placeTip(WorldGenLevel level, FoliageSetter leaves, RandomSource random, TreeFeature tree, BlockPos tip) {
        for (int drop = 1; drop <= TIP_DROP; drop++) {
            if (!tryPlaceLeaf(level, leaves, random, tree, tip.below(drop))) break;
        }
    }

    @Override
    public int foliageHeight(RandomSource random, int trunkHeight, TreeFeature tree) {
        return TIP_DROP + 1;
    }

    @Override
    protected boolean shouldSkipLocation(RandomSource random, int x, int y, int z, int radius, boolean doubleTrunk) {
        return false;
    }
}
