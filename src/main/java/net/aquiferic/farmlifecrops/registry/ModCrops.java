package net.aquiferic.farmlifecrops.registry;

import static net.aquiferic.farmlifecrops.registry.ModRegistries.CONTENT;

import net.aquiferic.diversitycore.api.registry.SimpleCropEntry;
import net.aquiferic.diversitycore.api.registry.VineEntry;
import net.minecraft.advancements.predicates.StatePropertiesPredicate;
import net.minecraft.core.registries.Registries;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Items;
import net.aquiferic.diversitycore.api.registry.BerryBushEntry;
import net.aquiferic.diversitycore.api.registry.CropEntry;
import net.aquiferic.diversitycore.api.registry.CropModelType;
import net.aquiferic.diversitycore.api.registry.FruitTreeEntry;
import net.aquiferic.diversitycore.api.registry.FruitPlacement;
import net.aquiferic.farmlifecrops.worldgen.BananaFoliagePlacer;
import net.aquiferic.farmlifecrops.worldgen.PalmFoliagePlacer;
import net.aquiferic.diversitycore.api.registry.HarvestMode;
import net.aquiferic.diversitycore.api.registry.HangingVineEntry;
import net.aquiferic.diversitycore.api.loot.CropLootTables;
import net.aquiferic.diversitycore.util.QS;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.feature.featuresize.TwoLayersFeatureSize;
import net.minecraft.world.level.levelgen.feature.trunkplacers.StraightTrunkPlacer;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.LootTable;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.MatchBlock;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;

public final class ModCrops {
    private static final String ANIMAL_FOODS = "c:animal_foods";
    private static final String CHICKEN_FOOD = "minecraft:chicken_food";
    private static final String PARROT_FOOD = "minecraft:parrot_food";
    private static final String VILLAGER_PICKS_UP = "minecraft:villager_picks_up";
    private static final String VILLAGER_PLANTABLE_SEEDS = "minecraft:villager_plantable_seeds";
    private static final String FRUIT = "c:foods/fruit";
    private static final String VEGETABLE = "c:foods/vegetable";
    private static final String[] DEFAULT_TAGS = {
        ANIMAL_FOODS, CHICKEN_FOOD, PARROT_FOOD, VILLAGER_PICKS_UP, VILLAGER_PLANTABLE_SEEDS, ModTags.SEED_BAG_REWARDS_ID
    };

    private static FoodProperties fp(int n, double s) {
        return QS.fp(n, s);
    }

    public static final SimpleCropEntry CABBAGE = CONTENT.crops().createSimple("cabbage")
        .model(CropModelType.CROSS)
        .displayName("Cabbage")
        .seed(seed -> seed.displayName("Cabbage Seeds").tag(DEFAULT_TAGS).tag("c:seeds/cabbage"))
        .produce(ModItems.CABBAGE)
        .register();

    public static final SimpleCropEntry RED_CABBAGE = CONTENT.crops().createSimple("red_cabbage")
        .model(CropModelType.CROSS)
        .displayName("Red Cabbage")
        .seed(seed -> seed.displayName("Red Cabbage Seeds").tag(DEFAULT_TAGS).tag("c:seeds/red_cabbage"))
        .produce(ModItems.RED_CABBAGE)
        .register();

    public static final SimpleCropEntry CAULIFLOWER = CONTENT.crops().createSimple("cauliflower")
        .model(CropModelType.CROSS)
        .displayName("Cauliflower")
        .seed(seed -> seed.displayName("Cauliflower Seeds").tag(DEFAULT_TAGS).tag("c:seeds/cauliflower"))
        .produce(ModItems.CAULIFLOWER)
        .register();

    public static final SimpleCropEntry BROCCOLI = CONTENT.crops().createSimple("broccoli")
        .model(CropModelType.CROSS)
        .displayName("Broccoli")
        .seed(seed -> seed.displayName("Broccoli Seeds").tag(DEFAULT_TAGS).tag("c:seeds/broccoli"))
        .produce(ModItems.BROCCOLI)
        .register();

    public static final SimpleCropEntry TOMATO = CONTENT.crops().createSimple("tomato")
        .displayName("Tomato")
        .seed(seed -> seed.displayName("Tomato Seeds").tag(DEFAULT_TAGS).tag("c:seeds/tomato"))
        .produce(ModItems.TOMATO)
        .loot(CropLootTables.crop().produce(1, 3, true).seeds(1).bonusSeeds(2).build())
        .register();

    public static final SimpleCropEntry CORN = CONTENT.crops().createSimple("corn")
        .model(CropModelType.CROSS)
        .textureRatio(1, 2)
        .displayName("Corn")
        .seed(seed -> 
            seed.displayName("Corn Kernel")
            .tag(DEFAULT_TAGS)
            .tag("c:seeds/corn")
            .properties(p -> p.food(fp(1, 0.5)))
        )
        .produce(ModItems.CORN)
        .loot(CropLootTables.crop().produce(1, 3, true).seeds(1).bonusSeeds(0).build())
        .register();

    public static final SimpleCropEntry SWEET_PEPPER = CONTENT.crops().createSimple("sweet_pepper")
        .displayName("Sweet Pepper")
        .seed(seed -> seed.displayName("Sweet Pepper Seeds").tag(DEFAULT_TAGS).tag("c:seeds/sweet_pepper", "c:seeds/bell_pepper"))
        .produce(ModItems.SWEET_PEPPER)
        .loot(CropLootTables.crop().produce(1, 3, true).seeds(1).bonusSeeds(2).build())
        .register();

    public static final SimpleCropEntry CHILLI_PEPPER = CONTENT.crops().createSimple("chilli_pepper")
        .displayName("Chilli Pepper")
        .seed(seed -> seed.displayName("Chilli Pepper Seeds").tag(DEFAULT_TAGS).tag("c:seeds/chilli_pepper", "c:seeds/chili_pepper"))
        .produce(ModItems.CHILLI_PEPPER)
        .loot(CropLootTables.crop().produce(1, 3, true).seeds(1).bonusSeeds(2).build())
        .register();

    public static final SimpleCropEntry EGGPLANT = CONTENT.crops().createSimple("eggplant")
        .displayName("Eggplant")
        .seed(seed -> seed.displayName("Eggplant Seeds").tag(DEFAULT_TAGS).tag("c:seeds/eggplant", "c:seeds/aubergine"))
        .produce(ModItems.EGGPLANT)
        .loot(CropLootTables.crop().produce(1, 2, true).seeds(1).bonusSeeds(2).build())
        .register();

    public static final SimpleCropEntry GREEN_PEA = CONTENT.crops().createSimple("green_pea")
        .textureRatio(1, 2)
        .displayName("Green Pea")
        .produce(ModItems.GREEN_PEA)
        .seed(seed -> seed.displayName("Green Pea Seeds").tag(DEFAULT_TAGS).tag("c:seeds/green_pea"))
        .loot(CropLootTables.crop().produce(2, 4, true).seeds(0).bonusSeeds(0).build())
        .register();

    public static final CropEntry RICE = CONTENT.crops().create("rice")
        .model(CropModelType.CROSS)
        .tall(HarvestMode.REGENERATE)
        .displayName("Rice")
        .shallowWater()
        .stages(5)
        .upperStages(5)
        .substrate(BlockTags.DIRT)
        .seed(seed -> seed.displayName("Rice").tag(DEFAULT_TAGS).tag("c:crops/rice").tag("c:seeds/rice"))
        .produce(ModItems.RICE_PANICLE)
        .loot(CropLootTables.crop().produce(2, 4, true).seeds(0).bonusSeeds(0).build())
        .register();

    public static final SimpleCropEntry PARSNIP = CONTENT.crops().createSimple("parsnip")
        .displayName("Parsnip")
        .seed(seed -> seed.displayName("Parsnip Seeds").tag(DEFAULT_TAGS).tag("c:seeds/parsnip"))
        .produce(ModItems.PARSNIP)
        .loot(CropLootTables.crop().produce(2, 4, true).seeds(1).bonusSeeds(2).build())
        .register();

    public static final SimpleCropEntry RADISH = CONTENT.crops().createSimple("radish")
        .displayName("Radish")
        .seed(seed -> seed.displayName("Radish Seeds").tag(DEFAULT_TAGS).tag("c:seeds/radish"))
        .produce(ModItems.RADISH)
        .loot(CropLootTables.crop().produce(2, 4, true).seeds(1).bonusSeeds(2).build())
        .register();

    public static final SimpleCropEntry TURNIP = CONTENT.crops().createSimple("turnip")
        .displayName("Turnip")
        .seed(seed -> seed.displayName("Turnip Seeds").tag(DEFAULT_TAGS).tag("c:seeds/turnip"))
        .produce(ModItems.TURNIP)
        .loot(CropLootTables.crop().produce(2, 4, true).seeds(1).bonusSeeds(2).build())
        .register();

    public static final SimpleCropEntry LEEK = CONTENT.crops().createSimple("leek")
        .displayName("Leek")
        .seed(seed -> seed.displayName("Leek Seeds").tag(DEFAULT_TAGS).tag("c:seeds/leek"))
        .produce(ModItems.LEEK)
        .loot(CropLootTables.crop().produce(2, 4, true).seeds(1).bonusSeeds(2).build())
        .register();

    public static final SimpleCropEntry LETTUCE = CONTENT.crops().createSimple("lettuce")
        .displayName("Lettuce")
        .seed(seed -> seed.displayName("Lettuce Seeds").tag(DEFAULT_TAGS).tag("c:seeds/lettuce"))
        .produce(ModItems.LETTUCE)
        .loot(CropLootTables.crop().produce(2, 4, true).seeds(1).bonusSeeds(2).build())
        .register();

    public static final SimpleCropEntry STRAWBERRY = CONTENT.crops().createSimple("strawberry")
        .displayName("Strawberry")
        .seed(seed -> seed.displayName("Strawberry Seeds").tag(DEFAULT_TAGS).tag("c:seeds/strawberry"))
        .produce(ModItems.STRAWBERRY)
        .loot(CropLootTables.crop().produce(2, 4, true).seeds(1).bonusSeeds(2).build())
        .register();

    public static final SimpleCropEntry PINEAPPLE = CONTENT.crops().createSimple("pineapple")
        .textureRatio(1, 2)
        .model(CropModelType.CROSS)
        .displayName("Pineapple")
        .seed(seed -> seed.displayName("Pineapple Shoots")
            .tag(VILLAGER_PICKS_UP, VILLAGER_PLANTABLE_SEEDS, ModTags.SEED_BAG_REWARDS_ID, "c:seeds/pineapple"))
        .produce(ModItems.PINEAPPLE)
        .register();

    public static final SimpleCropEntry CUCUMBER = CONTENT.crops().createSimple("cucumber")
        .textureRatio(1, 2)
        .displayName("Cucumber")
        .produce(ModItems.CUCUMBER)
        .seed(seed -> seed.displayName("Cucumber Seeds").tag(DEFAULT_TAGS).tag("c:seeds/cucumber"))
        .loot(CropLootTables.crop().produce(2, 4, true).seeds(1).bonusSeeds(2).build())
        .register();

    public static final SimpleCropEntry GARLIC = CONTENT.crops().createSimple("garlic")
        .displayName("Garlic")
        .selfSeeded()
        .produce(item -> 
            item.displayName("Garlic")
            .properties(p -> p.food(fp(1, 0.5)))
            .tag("c:crops/garlic", ANIMAL_FOODS, VILLAGER_PICKS_UP, VILLAGER_PLANTABLE_SEEDS, VEGETABLE)
        )
        .loot(CropLootTables.crop().produce(1, 2, true).seeds(1).bonusSeeds(0).build())
        .register();

    public static final SimpleCropEntry ONION = CONTENT.crops().createSimple("onion")
        .displayName("Onion")
        .selfSeeded()
        .produce(item -> 
            item.displayName("Onion")
            .properties(p -> p.food(fp(2, 0.25)))
            .tag("c:crops/onion", ANIMAL_FOODS, VILLAGER_PICKS_UP, VILLAGER_PLANTABLE_SEEDS, VEGETABLE)
        )
        .loot(CropLootTables.crop().produce(1, 2, true).seeds(1).bonusSeeds(0).build())
        .register();

    public static final SimpleCropEntry GINGER = CONTENT.crops().createSimple("ginger")
        .displayName("Ginger")
        .selfSeeded()
        .produce(item -> 
            item.displayName("Ginger")
            .properties(p -> p.food(fp(2, 0.25)))
            .tag("c:crops/ginger", ANIMAL_FOODS, VILLAGER_PICKS_UP, VILLAGER_PLANTABLE_SEEDS, VEGETABLE)
        )
        .loot(CropLootTables.crop().produce(1, 3, true).seeds(1).bonusSeeds(0).build())
        .register();

    public static final SimpleCropEntry SOYBEAN = CONTENT.crops().createSimple("soybean")
        .displayName("Soybean")
        .selfSeeded()
        .produce(item ->
            item.displayName("Soybean")
            .tag("c:crops/soybean", "c:seeds/soybean", ANIMAL_FOODS, VILLAGER_PICKS_UP, VILLAGER_PLANTABLE_SEEDS, CHICKEN_FOOD, ModTags.SEED_BAG_REWARDS_ID)
        )
        .loot(context -> {
            var edamameAge = MatchBlock.blockMatches(context.registries().lookupOrThrow(Registries.BLOCK),
                context.block(), StatePropertiesPredicate.Builder.properties()
                    .hasProperty(context.ageProperty().orElseThrow(), 6));
            return CropLootTables.crop().produce(1, 4, true).seeds(1).bonusSeeds(0).build().create(context)
                .withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1))
                    .when(edamameAge)
                    .add(LootItem.lootTableItem(ModItems.EDAMAME.get())
                        .apply(SetItemCountFunction.setCount(ContextIntProviders.between(2, 5)))));
        })
        .register();

    public static final BerryBushEntry CRANBERRY_BUSH = CONTENT.crops().createBerryBush("cranberry_bush", "cranberry")
        .displayName("Cranberry Bush")
        .hurtsEntity(false)
        .berry(item -> item.displayName("Cranberry")
            .properties(p -> p.food(fp(2, 0.25)))
            .tag("c:crops/cranberry", "minecraft:fox_food", FRUIT, VILLAGER_PICKS_UP))
        .register();

    public static final BerryBushEntry BLUEBERRY_BUSH = CONTENT.crops().createBerryBush("blueberry_bush", "blueberry")
        .displayName("Blueberry Bush")
        .hurtsEntity(false)
        .berry(item -> item.displayName("Blueberry")
            .properties(p -> p.food(fp(2, 0.25)))
            .tag("c:crops/blueberry", "minecraft:fox_food", FRUIT, VILLAGER_PICKS_UP))
        .register();

    public static final BerryBushEntry TEA_BUSH = CONTENT.crops().createBerryBush("tea_bush", "tea_seeds")
        .displayName("Tea Bush")
        .hurtsEntity(false)
        .berry(item -> item.displayName("Tea Seeds").tag("c:seeds", "c:seeds/tea"))
        .produce(ModItems.TEA_LEAVES)
        .register();

    public static final HangingVineEntry GRAPE_VINES = CONTENT.crops().createHangingVine("grape_vines", "grape")
        .displayName("Grape Vines")
        .plantableOn(ModTags.TRELLIS_PLANTABLE)
        .trellisCanopy(ModTags.TRELLIS_SUPPORTS)
        .allowNonSturdySupport(BlockTags.LEAVES)
        .maxAge(3)
        .berry(item -> item.displayName("Grape")
            .properties(p -> p.food(fp(3, 0.5)))
            .tag("c:crops/grape", FRUIT, VILLAGER_PICKS_UP))
        .register();

    public static final HangingVineEntry KIWIFRUIT_VINES = CONTENT.crops().createHangingVine("kiwifruit_vines", "kiwifruit")
        .displayName("Kiwifruit Vines")
        .plantableOn(ModTags.TRELLIS_PLANTABLE)
        .trellisCanopy(ModTags.TRELLIS_SUPPORTS)
        .allowNonSturdySupport(BlockTags.LEAVES)
        .maxAge(0)
        .allowManualExtension(false)
        .berry(item -> item.displayName("Kiwifruit")
            .properties(p -> p.food(fp(2, 0.5)))
            .tag("c:crops/kiwifruit", FRUIT, VILLAGER_PICKS_UP))
        .register();

    public static final VineEntry VANILLA_VINES = CONTENT.crops().createVine("vanilla_vines", "vanilla")
        .displayName("Vanilla Vines")
        .plantableOn(ModTags.VANILLA_PLANTABLE)
        .berry(item -> item.displayName("Vanilla").tag("c:crops/vanilla"))
        .register();

    public static final VineEntry PASSION_FRUIT_VINES = CONTENT.crops().createVine("passion_fruit_vines", "passion_fruit")
        .displayName("Passion Fruit Vines")
        .plantableOn(ModTags.PASSION_FRUIT_PLANTABLE)
        .berry(item -> item.displayName("Passion Fruit").properties(p -> p.food(fp(2, 0.5))).tag("c:crops/passion_fruit", FRUIT))
        .register();

    public static final VineEntry DRAGON_FRUIT_VINES = CONTENT.crops().createVine("dragon_fruit_vines", "dragon_fruit")
        .displayName("Dragon Fruit Vines")
        .plantableOn(ModTags.DRAGON_FRUIT_PLANTABLE)
        .berry(item -> item.displayName("Dragon Fruit").properties(p -> p.food(fp(2, 0.5))).tag("c:crops/dragon_fruit", FRUIT))
        .register();

    public static final FruitTreeEntry APPLE_TREE = CONTENT.crops().createFruitTree("apple")
        .trunk(Blocks.OAK_LOG)
        .leaves(Blocks.OAK_LEAVES)
        .displayName("Apple Sapling")
        .fruit(() -> Items.APPLE)
        .register();

    public static final FruitTreeEntry CHERRY_TREE = CONTENT.crops().createFruitTree("cherry")
        .trunk(Blocks.CHERRY_LOG)
        .leaves(Blocks.CHERRY_LEAVES)
        .displayName("Cherry Sapling")
        .fruit(item -> item.displayName("Cherry")
            .properties(p -> p.food(fp(2, 0.25)))
            .tag("c:crops/cherry", FRUIT, VILLAGER_PICKS_UP))
        .register();

    public static final FruitTreeEntry LEMON_TREE = CONTENT.crops().createFruitTree("lemon")
        .trunk(Blocks.OAK_LOG)
        .leaves(Blocks.OAK_LEAVES)
        .displayName("Lemon Sapling")
        .fruit(item -> item.displayName("Lemon")
            .properties(p -> p.food(fp(2, 0.25)))
            .tag("c:crops/lemon", FRUIT, VILLAGER_PICKS_UP))
        .register();

    public static final FruitTreeEntry ORANGE_TREE = CONTENT.crops().createFruitTree("orange")
        .trunk(Blocks.OAK_LOG)
        .leaves(Blocks.OAK_LEAVES)
        .displayName("Orange Sapling")
        .fruit(item -> item.displayName("Orange")
            .properties(p -> p.food(fp(2, 0.75)))
            .tag("c:crops/orange", FRUIT, VILLAGER_PICKS_UP))
        .register();

    public static final FruitTreeEntry MANGO_TREE = CONTENT.crops().createFruitTree("mango")
        .trunk(Blocks.JUNGLE_LOG)
        .leaves(Blocks.JUNGLE_LEAVES)
        .displayName("Mango Sapling")
        .fruit(item -> item.displayName("Mango")
            .properties(p -> p.food(fp(3, 0.5)))
            .tag("c:crops/mango", FRUIT, VILLAGER_PICKS_UP))
        .register();

    public static final FruitTreeEntry BANANA_TREE = CONTENT.crops().createFruitTree("banana")
        .trunk(ModBlocks.BANANA_STEM)
        .leaves(Blocks.JUNGLE_LEAVES)
        .shape(new StraightTrunkPlacer(4, 2, 0), new BananaFoliagePlacer(), new TwoLayersFeatureSize(1, 0, 1))
        .fruitPlacement(FruitPlacement.UNDER_CROWN)
        .displayName("Banana Sapling")
        .fruit(item -> item.displayName("Banana")
            .properties(p -> p.food(fp(2, 0.5)))
            .tag("c:crops/banana", FRUIT, VILLAGER_PICKS_UP))
        .harvestLoot(context -> LootTable.lootTable()
            .withPool(LootPool.lootPool().setRolls(ContextIntProviders.exactly(1))
                .add(LootItem.lootTableItem(context.fruit())
                    .apply(SetItemCountFunction.setCount(ContextIntProviders.between(2, 4))))))
        .register();

    public static final FruitTreeEntry COCONUT_TREE = CONTENT.crops().createFruitTree("coconut")
        .trunk(Blocks.JUNGLE_LOG)
        .leaves(Blocks.JUNGLE_LEAVES)
        .shape(new StraightTrunkPlacer(5, 3, 0), new PalmFoliagePlacer(), new TwoLayersFeatureSize(1, 0, 1))
        .fruitPlacement(FruitPlacement.UNDER_CROWN)
        .displayName("Coconut Sapling")
        .fruit(item -> item.displayName("Coconut")
            .properties(p -> p.food(fp(2, 0.5)))
            .tag("c:crops/coconut", FRUIT, VILLAGER_PICKS_UP))
        .register();

    public static final FruitTreeEntry PEACH_TREE = CONTENT.crops().createFruitTree("peach")
        .trunk(Blocks.OAK_LOG)
        .leaves(Blocks.OAK_LEAVES)
        .displayName("Peach Sapling")
        .fruit(item -> item.displayName("Peach")
            .properties(p -> p.food(fp(2, 0.5)))
            .tag("c:crops/peach", FRUIT, VILLAGER_PICKS_UP))
        .register();

    private ModCrops() {
    }

    static void init() {
    }
}
