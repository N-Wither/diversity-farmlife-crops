package net.aquiferic.farmlifecrops.worldgen;

import com.mojang.serialization.Codec;
import java.util.function.Predicate;
import java.util.function.Supplier;
import net.aquiferic.farmlifecrops.config.WorldgenConfig;
import net.aquiferic.farmlifecrops.config.WorldgenConfig.VineChances;
import net.aquiferic.farmlifecrops.registry.ModCrops;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Direction;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CaveVines;
import net.minecraft.world.level.block.VineBlock;
import net.minecraft.world.level.block.state.BlockState;
import org.jspecify.annotations.Nullable;

enum WildVineCrop implements StringRepresentable {
    VANILLA("vanilla", BiomeTags.IS_JUNGLE, WorldgenConfig.VANILLA, () -> ModCrops.VANILLA_VINES.block().get()),
    PASSION_FRUIT("passion_fruit", BiomeTags.IS_JUNGLE, WorldgenConfig.PASSION_FRUIT, () -> ModCrops.PASSION_FRUIT_VINES.block().get()),
    GRAPE("grape", BiomeTags.IS_FOREST, WorldgenConfig.GRAPE, () -> ModCrops.GRAPE_VINES.head().get()),
    KIWIFRUIT("kiwifruit", BiomeTags.IS_FOREST, WorldgenConfig.KIWIFRUIT, () -> ModCrops.KIWIFRUIT_VINES.head().get());

    static final Codec<WildVineCrop> CODEC = StringRepresentable.fromEnum(WildVineCrop::values);

    private final String name;
    private final TagKey<Biome> biomeTag;
    private final VineChances chances;
    private final Supplier<Block> block;

    WildVineCrop(String name, TagKey<Biome> biomeTag, VineChances chances, Supplier<Block> block) {
        this.name = name;
        this.biomeTag = biomeTag;
        this.chances = chances;
        this.block = block;
    }

    @Override
    public String getSerializedName() {
        return name;
    }

    TagKey<Biome> biomeTag() {
        return biomeTag;
    }

    VineChances chances() {
        return chances;
    }

    boolean hangsFromLeaves() {
        return biomeTag.equals(BiomeTags.IS_FOREST);
    }

    @Nullable Placement findPlacement(WorldGenLevel level, BlockPos support, RandomSource random,
            Predicate<BlockPos> allowsPosition, boolean replaceVanillaVines) {
        var supportState = level.getBlockState(support);
        if (hangsFromLeaves()) {
            return supportState.is(Blocks.OAK_LEAVES)
                    ? placement(level, support.below(), ripeState(), allowsPosition, BlockState::isAir) : null;
        }

        if (!supportState.is(BlockTags.LOGS)) {
            return null;
        }

        return findSidePlacement(level, support, random, ripeState(), allowsPosition, replaceVanillaVines);
    }

    static @Nullable Placement findSidePlacement(WorldGenLevel level, BlockPos support, RandomSource random,
            BlockState ripe, Predicate<BlockPos> allowsPosition, boolean replaceVanillaVines) {
        for (var outward : Direction.Plane.HORIZONTAL.shuffledCopy(random)) {
            var towardSupport = outward.getOpposite();
            if (!VineBlock.isAcceptableNeighbour(level, support, towardSupport)) {
                continue;
            }
            var face = VineBlock.getPropertyForFace(towardSupport);
            var state = ripe.setValue(face, true);
            var placement = placement(level, support.relative(outward), state, allowsPosition,
                    target -> target.isAir() || replaceVanillaVines && target.is(Blocks.VINE) && target.getValue(face));
            if (placement != null) {
                return placement;
            }
        }
        return null;
    }

    private BlockState ripeState() {
        return block.get().defaultBlockState().setValue(CaveVines.BERRIES, true);
    }

    private static @Nullable Placement placement(WorldGenLevel level, BlockPos pos, BlockState state,
            Predicate<BlockPos> allowsPosition, Predicate<BlockState> canReplace) {
        if (level.isOutsideBuildHeight(pos) || !allowsPosition.test(pos) || !canReplace.test(level.getBlockState(pos))
                || !state.canSurvive(level, pos)) {
            return null;
        }
        return new Placement(pos, state);
    }

    record Placement(BlockPos pos, BlockState state) {
    }
}
