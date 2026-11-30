package net.aquiferic.farmlifecrops.config;

import net.neoforged.neoforge.common.ModConfigSpec;

public final class WorldgenConfig {
    public static final ModConfigSpec SPEC;
    public static final ModConfigSpec.BooleanValue GENERATE_BLUEBERRY_BUSHES;
    public static final ModConfigSpec.BooleanValue GENERATE_CRANBERRY_BUSHES;
    public static final VineChances VANILLA;
    public static final VineChances PASSION_FRUIT;
    public static final VineChances GRAPE;
    public static final VineChances KIWIFRUIT;
    public static final ModConfigSpec.DoubleValue APPLE_TREE_WILD_CHANCE;
    public static final ModConfigSpec.DoubleValue CHERRY_TREE_WILD_CHANCE;
    public static final ModConfigSpec.DoubleValue LEMON_TREE_WILD_CHANCE;
    public static final ModConfigSpec.DoubleValue MANGO_TREE_WILD_CHANCE;

    static {
        var builder = new ModConfigSpec.Builder();
        builder.translation("farmlifecrops.configuration.worldgen").push("worldgen");
        GENERATE_BLUEBERRY_BUSHES = builder
            .comment("Generate wild blueberry bushes in new chunks.")
            .translation("farmlifecrops.configuration.worldgen.blueberry")
            .worldRestart()
            .define("generateBlueberryBushes", true);
        GENERATE_CRANBERRY_BUSHES = builder
            .comment("Generate wild cranberry bushes in new chunks.")
            .translation("farmlifecrops.configuration.worldgen.cranberry")
            .worldRestart()
            .define("generateCranberryBushes", true);
        VANILLA = vineChances(builder, "vanilla", "vanilla", "vanilla", "jungle saplings", 0.50);
        PASSION_FRUIT = vineChances(builder, "passionFruit", "passion_fruit", "passion fruit", "jungle saplings", 0.50);
        GRAPE = vineChances(builder, "grape", "grape", "grape", "oak saplings", 0.25);
        KIWIFRUIT = vineChances(builder, "kiwifruit", "kiwifruit", "kiwifruit", "oak saplings", 0.25);
        APPLE_TREE_WILD_CHANCE = fruitTreeChance(builder, "apple");
        CHERRY_TREE_WILD_CHANCE = fruitTreeChance(builder, "cherry");
        LEMON_TREE_WILD_CHANCE = fruitTreeChance(builder, "lemon");
        MANGO_TREE_WILD_CHANCE = fruitTreeChance(builder, "mango");
        builder.pop();
        SPEC = builder.build();
    }

    private static ModConfigSpec.DoubleValue fruitTreeChance(ModConfigSpec.Builder builder, String fruit) {
        return builder
                .comment("Chance per eligible new chunk to attempt generating wild " + fruit + " trees. 0 disables it.")
                .translation("farmlifecrops.configuration.worldgen." + fruit + "_tree")
                .worldRestart()
                .defineInRange(fruit + "TreeWildChance", 0.10, 0.0, 1.0);
    }

    private static VineChances vineChances(ModConfigSpec.Builder builder, String key, String translationKey,
            String crop, String saplings, double wildChance) {
        var translation = "farmlifecrops.configuration.worldgen." + translationKey;
        var wild = builder
                .comment("Chance per eligible new chunk to attempt generating wild " + crop + " vines. 0 disables it.")
                .translation(translation + ".wild")
                .worldRestart()
                .defineInRange(key + "WildChance", wildChance, 0.0, 1.0);
        var sapling = builder
                .comment("Chance to generate " + crop + " vines when " + saplings + " grow near flowers. 0 disables it.")
                .translation(translation + ".sapling")
                .worldRestart()
                .defineInRange(key + "SaplingChance", 0.05, 0.0, 1.0);
        return new VineChances(wild, sapling);
    }

    public record VineChances(ModConfigSpec.DoubleValue wild, ModConfigSpec.DoubleValue sapling) {
    }

    private WorldgenConfig() {
    }
}
