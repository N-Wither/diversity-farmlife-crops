package net.aquiferic.farmlifecrops.worldgen;

import com.mojang.serialization.Codec;
import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.aquiferic.farmlifecrops.FarmLifeCrops;
import net.aquiferic.farmlifecrops.config.WorldgenConfig;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep.Decoration;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.Tags;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.ModifiableBiomeInfo;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public record BerryBushBiomeModifier(
        HolderSet<Biome> biomes, boolean snowy, Holder<PlacedFeature> blueberry, Holder<PlacedFeature> cranberry)
        implements BiomeModifier {
    private static final MapCodec<BerryBushBiomeModifier> CODEC = RecordCodecBuilder.mapCodec(instance -> instance
            .group(
                    Biome.LIST_CODEC.fieldOf("biomes").forGetter(BerryBushBiomeModifier::biomes),
                    Codec.BOOL.fieldOf("snowy").forGetter(BerryBushBiomeModifier::snowy),
                    PlacedFeature.CODEC.fieldOf("blueberry").forGetter(BerryBushBiomeModifier::blueberry),
                    PlacedFeature.CODEC.fieldOf("cranberry").forGetter(BerryBushBiomeModifier::cranberry))
            .apply(instance, BerryBushBiomeModifier::new));

    private static final DeferredRegister<MapCodec<? extends BiomeModifier>> SERIALIZERS = DeferredRegister
            .create(NeoForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, FarmLifeCrops.MODID);

    public static void register(IEventBus bus) {
        SERIALIZERS.register("berry_bushes", () -> CODEC);
        SERIALIZERS.register(bus);
    }

    @Override
    public void modify(RegistryAccess registries, Holder<Biome> biome, Phase phase,
            ModifiableBiomeInfo.BiomeInfo.Builder builder) {
        if (phase != Phase.ADD || !biomes.contains(biome) || biome.is(Tags.Biomes.IS_SNOWY) != snowy) {
            return;
        }

        var generation = builder.getGenerationSettings();
        if (WorldgenConfig.GENERATE_BLUEBERRY_BUSHES.get()) {
            generation.addFeature(Decoration.VEGETAL_DECORATION, blueberry);
        }
        if (WorldgenConfig.GENERATE_CRANBERRY_BUSHES.get()) {
            generation.addFeature(Decoration.VEGETAL_DECORATION, cranberry);
        }
    }

    @Override
    public MapCodec<? extends BiomeModifier> codec() {
        return CODEC;
    }
}
