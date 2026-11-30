package net.aquiferic.farmlifecrops.worldgen;

import com.mojang.serialization.MapCodec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.aquiferic.farmlifecrops.FarmLifeCrops;
import net.minecraft.core.Holder;
import net.minecraft.core.HolderSet;
import net.minecraft.core.RegistryAccess;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.levelgen.GenerationStep.Decoration;
import net.minecraft.world.level.levelgen.placement.PlacedFeature;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.world.BiomeModifier;
import net.neoforged.neoforge.common.world.ModifiableBiomeInfo;
import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.NeoForgeRegistries;

public record FruitTreeBiomeModifier(HolderSet<Biome> biomes, HolderSet<PlacedFeature> features) implements BiomeModifier {
    private static final MapCodec<FruitTreeBiomeModifier> CODEC = RecordCodecBuilder.mapCodec(instance -> instance.group(
            Biome.LIST_CODEC.fieldOf("biomes").forGetter(FruitTreeBiomeModifier::biomes),
            PlacedFeature.LIST_CODEC.fieldOf("features").forGetter(FruitTreeBiomeModifier::features)
    ).apply(instance, FruitTreeBiomeModifier::new));
    private static final DeferredRegister<MapCodec<? extends BiomeModifier>> SERIALIZERS =
            DeferredRegister.create(NeoForgeRegistries.Keys.BIOME_MODIFIER_SERIALIZERS, FarmLifeCrops.MODID);

    public static void register(IEventBus bus) {
        SERIALIZERS.register("fruit_trees", () -> CODEC);
        SERIALIZERS.register(bus);
    }

    @Override
    public void modify(RegistryAccess registries, Holder<Biome> biome, Phase phase,
            ModifiableBiomeInfo.BiomeInfo.Builder builder) {
        if (phase == Phase.ADD && biomes.contains(biome)) {
            // Give the fruit trees room before the biome places its ordinary trees.
            builder.getGenerationSettings().getFeatures(Decoration.VEGETAL_DECORATION)
                    .addAll(0, features.stream().toList());
        }
    }

    @Override
    public MapCodec<FruitTreeBiomeModifier> codec() {
        return CODEC;
    }
}
