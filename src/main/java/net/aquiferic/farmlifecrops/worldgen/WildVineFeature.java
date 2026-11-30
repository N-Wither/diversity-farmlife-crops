package net.aquiferic.farmlifecrops.worldgen;

import com.mojang.serialization.MapCodec;
import java.util.function.Predicate;
import net.minecraft.core.BlockPos;
import net.minecraft.util.RandomSource;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;

record WildVineFeature(WildVineCrop crop) implements Feature {
    static final MapCodec<WildVineFeature> CODEC = WildVineCrop.CODEC.fieldOf("crop")
            .xmap(WildVineFeature::new, WildVineFeature::crop);
    private static final int COLUMN_ATTEMPTS = 16;
    private static final int SEARCH_DEPTH = 32;
    private static final int MAX_LOG_VINES = 4;

    @Override
    public MapCodec<WildVineFeature> codec() {
        return CODEC;
    }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator generator, RandomSource random, BlockPos origin) {
        double chance = crop.chances().wild().get();
        if (chance == 0.0 || random.nextDouble() >= chance) {
            return false;
        }

        int maxPlacements = crop.hangsFromLeaves() ? 1 : MAX_LOG_VINES;
        int placed = 0;
        var chunk = ChunkPos.containing(origin);
        var support = new BlockPos.MutableBlockPos();
        Predicate<BlockPos> inBiome = pos -> level.getBiome(pos).is(crop.biomeTag());
        for (int attempt = 0; attempt < COLUMN_ATTEMPTS; attempt++) {
            // Keep the support and all possible attachment faces inside this chunk.
            int x = chunk.getMinBlockX() + 1 + random.nextInt(14);
            int z = chunk.getMinBlockZ() + 1 + random.nextInt(14);
            // At this stage the live heightmap includes the trees placed during vegetation decoration.
            int top = level.getHeight(Heightmap.Types.WORLD_SURFACE, x, z) - 1;
            int bottom = Math.max(level.getMinY(), top - SEARCH_DEPTH + 1);
            for (int y = top; y >= bottom; y--) {
                support.set(x, y, z);
                var placement = crop.findPlacement(level, support, random, inBiome, true);
                if (placement != null && level.setBlock(placement.pos(), placement.state(), Block.UPDATE_CLIENTS)) {
                    placed++;
                    if (placed == maxPlacements) {
                        return true;
                    }
                }
            }
        }
        return placed > 0;
    }
}
