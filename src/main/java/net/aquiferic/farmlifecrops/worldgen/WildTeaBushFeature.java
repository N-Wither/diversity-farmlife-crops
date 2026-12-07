package net.aquiferic.farmlifecrops.worldgen;

import com.mojang.serialization.MapCodec;
import java.util.ArrayList;
import net.aquiferic.farmlifecrops.FarmLifeCrops;
import net.aquiferic.farmlifecrops.config.WorldgenConfig;
import net.aquiferic.farmlifecrops.registry.ModCrops;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.tags.BlockTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.util.Util;
import net.minecraft.world.level.ChunkPos;
import net.minecraft.world.level.WorldGenLevel;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SweetBerryBushBlock;
import net.minecraft.world.level.chunk.ChunkGenerator;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.feature.Feature;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

public final class WildTeaBushFeature implements Feature {
    private static final MapCodec<WildTeaBushFeature> CODEC = MapCodec.unit(new WildTeaBushFeature());
    private static final TagKey<Biome> BIOMES = TagKey.create(Registries.BIOME,
            Identifier.fromNamespaceAndPath(FarmLifeCrops.MODID, "has_wild_tea_bushes"));
    private static final int PATCH_RADIUS = 4;
    private static final int MIN_BUSHES = 3;
    private static final int MAX_BUSHES = 6;

    private WildTeaBushFeature() {
    }

    public static void register(IEventBus bus) {
        var features = DeferredRegister.create(Registries.FEATURE_TYPE, FarmLifeCrops.MODID);
        features.register("wild_tea_bush", () -> CODEC);
        features.register(bus);
    }

    @Override
    public MapCodec<WildTeaBushFeature> codec() {
        return CODEC;
    }

    @Override
    public boolean place(WorldGenLevel level, ChunkGenerator generator, RandomSource random, BlockPos origin) {
        double chance = WorldgenConfig.TEA_BUSH_WILD_CHANCE.get();
        if (chance == 0.0 || random.nextDouble() >= chance) {
            return false;
        }

        var bush = ModCrops.TEA_BUSH.block().get().defaultBlockState()
                .setValue(SweetBerryBushBlock.AGE, SweetBerryBushBlock.MAX_AGE);
        var chunk = ChunkPos.containing(origin);
        int minX = Math.max(chunk.getMinBlockX(), origin.getX() - PATCH_RADIUS);
        int maxX = Math.min(chunk.getMaxBlockX(), origin.getX() + PATCH_RADIUS);
        int minZ = Math.max(chunk.getMinBlockZ(), origin.getZ() - PATCH_RADIUS);
        int maxZ = Math.min(chunk.getMaxBlockZ(), origin.getZ() + PATCH_RADIUS);
        var sites = new ArrayList<BlockPos>();
        for (int x = minX; x <= maxX; x++) {
            for (int z = minZ; z <= maxZ; z++) {
                int y = level.getHeight(Heightmap.Types.MOTION_BLOCKING_NO_LEAVES, x, z);
                var pos = new BlockPos(x, y, z);
                if (!level.isOutsideBuildHeight(pos) && level.ensureCanWrite(pos) && level.isEmptyBlock(pos)
                        && level.getBlockState(pos.below()).is(BlockTags.SUBSTRATE_OVERWORLD)
                        && level.getBiome(pos).is(BIOMES) && bush.canSurvive(level, pos)) {
                    sites.add(pos);
                }
            }
        }

        // Find enough valid sites before placing any bushes.
        if (sites.size() < MIN_BUSHES) {
            return false;
        }
        Util.shuffle(sites, random);
        int count = random.nextIntBetweenInclusive(MIN_BUSHES, Math.min(MAX_BUSHES, sites.size()));
        for (int index = 0; index < count; index++) {
            level.setBlock(sites.get(index), bush, Block.UPDATE_CLIENTS);
        }
        return true;
    }
}
