package net.aquiferic.farmlifecrops.worldgen;

import com.mojang.serialization.MapCodec;
import java.util.LinkedHashMap;
import java.util.function.Predicate;
import java.util.stream.IntStream;
import net.aquiferic.farmlifecrops.FarmLifeCrops;
import net.aquiferic.farmlifecrops.config.WorldgenConfig;
import net.aquiferic.farmlifecrops.registry.ModCrops;
import net.aquiferic.farmlifecrops.registry.ModTags;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Util;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.CaveVines;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;

record WildDragonFruitFeature() implements Feature {
    static final MapCodec<WildDragonFruitFeature> CODEC = MapCodec.unit(WildDragonFruitFeature::new);
    private static final TagKey<Biome> BIOMES = TagKey.create(Registries.BIOME,
            Identifier.fromNamespaceAndPath(FarmLifeCrops.MODID, "has_wild_dragon_fruit"));
    private static final int MIN_PLANTS = 4;
    private static final int MAX_PLANTS = 12;
    private static final int INNER_CHUNK_WIDTH = 14;
    private static final int SEARCH_DEPTH = 32;

    @Override
    public MapCodec<WildDragonFruitFeature> codec() {
        return CODEC;
    }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator generator, RandomSource random, BlockPos origin) {
        double chance = WorldgenConfig.DRAGON_FRUIT_WILD_CHANCE.get();
        if (chance == 0.0 || random.nextDouble() >= chance) {
            return false;
        }

        int target = MIN_PLANTS + random.nextInt(MAX_PLANTS - MIN_PLANTS + 1);
        var chunk = ChunkPos.containing(origin);
        var ripe = ModCrops.DRAGON_FRUIT_VINES.block().get().defaultBlockState().setValue(CaveVines.BERRIES, true);
        var plants = new LinkedHashMap<BlockPos, BlockState>();
        Predicate<BlockPos> available = pos -> !plants.containsKey(pos) && level.getBiome(pos).is(BIOMES);
        var columns = Util.toShuffledList(IntStream.range(0, INNER_CHUNK_WIDTH * INNER_CHUNK_WIDTH), random);
        var support = new BlockPos.MutableBlockPos();
        for (int column : columns) {
            // Leave a one-block margin for vines attached to the sides of supports.
            int x = chunk.getMinBlockX() + 1 + column % INNER_CHUNK_WIDTH;
            int z = chunk.getMinBlockZ() + 1 + column / INNER_CHUNK_WIDTH;
            int top = level.getHeight(Heightmap.Types.WORLD_SURFACE, x, z) - 1;
            int bottom = Math.max(level.getMinY(), top - SEARCH_DEPTH + 1);
            for (int y = top; y >= bottom && plants.size() < target; y--) {
                support.set(x, y, z);
                if (!level.getBlockState(support).is(ModTags.DRAGON_FRUIT_PLANTABLE)) {
                    continue;
                }

                while (plants.size() < target) {
                    var plant = WildVineCrop.findSidePlacement(level, support, random, ripe, available, true);
                    if (plant == null) {
                        break;
                    }
                    plants.put(plant.pos(), plant.state());
                }
            }
            if (plants.size() == target) {
                break;
            }
        }

        if (plants.size() < MIN_PLANTS) {
            return false;
        }

        plants.forEach((pos, state) -> level.setBlock(pos, state, Block.UPDATE_CLIENTS));
        return true;
    }
}
