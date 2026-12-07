package net.aquiferic.farmlifecrops.worldgen;

import com.mojang.serialization.MapCodec;
import net.aquiferic.farmlifecrops.FarmLifeCrops;
import net.aquiferic.farmlifecrops.config.WorldgenConfig;
import net.minecraft.core.BlockPos;
import net.minecraft.core.registries.Registries;
import net.minecraft.util.RandomSource;
import net.minecraft.util.StringRepresentable;
import net.minecraft.world.level.levelgen.placement.PlacementContext;
import net.minecraft.world.level.levelgen.placement.PlacementFilter;
import net.minecraft.world.level.levelgen.placement.PlacementModifier;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.neoforge.registries.DeferredRegister;

public record FruitTreeChanceFilter(Tree tree) implements PlacementFilter {
    private static final MapCodec<FruitTreeChanceFilter> CODEC = StringRepresentable.fromEnum(Tree::values)
            .fieldOf("tree").xmap(FruitTreeChanceFilter::new, FruitTreeChanceFilter::tree);
    private static final DeferredRegister<MapCodec<? extends PlacementModifier>> MODIFIERS =
            DeferredRegister.create(Registries.PLACEMENT_MODIFIER_TYPE, FarmLifeCrops.MODID);

    public static void register(IEventBus bus) {
        MODIFIERS.register("fruit_tree_chance", () -> CODEC);
        MODIFIERS.register(bus);
    }

    @Override
    public boolean shouldPlace(PlacementContext context, RandomSource random, BlockPos origin) {
        double chance = tree.chance.get();
        return chance > 0.0 && random.nextDouble() < chance;
    }

    @Override
    public MapCodec<FruitTreeChanceFilter> codec() {
        return CODEC;
    }

    public enum Tree implements StringRepresentable {
        APPLE("apple", WorldgenConfig.APPLE_TREE_WILD_CHANCE),
        CHERRY("cherry", WorldgenConfig.CHERRY_TREE_WILD_CHANCE),
        LEMON("lemon", WorldgenConfig.LEMON_TREE_WILD_CHANCE),
        MANGO("mango", WorldgenConfig.MANGO_TREE_WILD_CHANCE),
        BANANA("banana", WorldgenConfig.BANANA_TREE_WILD_CHANCE),
        COCONUT("coconut", WorldgenConfig.COCONUT_TREE_WILD_CHANCE),
        PEACH("peach", WorldgenConfig.PEACH_TREE_WILD_CHANCE),
        ORANGE("orange", WorldgenConfig.ORANGE_TREE_WILD_CHANCE);

        private final String name;
        private final ModConfigSpec.DoubleValue chance;

        Tree(String name, ModConfigSpec.DoubleValue chance) {
            this.name = name;
            this.chance = chance;
        }

        @Override
        public String getSerializedName() {
            return name;
        }
    }
}
