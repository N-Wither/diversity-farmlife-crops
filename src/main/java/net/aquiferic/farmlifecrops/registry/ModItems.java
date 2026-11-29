package net.aquiferic.farmlifecrops.registry;

import static net.aquiferic.farmlifecrops.registry.ModRegistries.CONTENT;

import net.aquiferic.diversitycore.api.registry.ItemBuilder;
import net.aquiferic.diversitycore.api.registry.ContentRegistry.Items;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.Item;
import net.neoforged.neoforge.registries.DeferredItem;

public final class ModItems {
    private static Items ITEMS = CONTENT.items();
    private static final String VILLAGER_PICKS_UP = "minecraft:villager_picks_up";
    private static final String FRUITS = "c:fruits";

    private static ItemBuilder<Item> makeCrop(String id, int nutrition, double saturation, String... tags) {
        return makeCrop(id, nutrition, (float) saturation, tags);
    }
    private static ItemBuilder<Item> makeCrop(String id, int nutrition, float saturation, String... tags) {
        return ITEMS.create(id)
            .properties(p -> p.food(new FoodProperties.Builder().nutrition(nutrition).saturationModifier(saturation).build()))
            .tag(tags)
            .tag(VILLAGER_PICKS_UP);
    }

    public static final DeferredItem<Item> CABBAGE       = makeCrop("cabbage", 3, 0.5, "c:crops/cabbage").displayName("Cabbage").register();
    public static final DeferredItem<Item> RED_CABBAGE   = makeCrop("red_cabbage", 3, 0.5, "c:crops/red_cabbage").displayName("Red Cabbage").register();
    public static final DeferredItem<Item> CAULIFLOWER   = makeCrop("cauliflower", 3, 0.67, "c:crops/cauliflower").displayName("Cauliflower").register();
    public static final DeferredItem<Item> BROCCOLI      = makeCrop("broccoli", 3, 0.67, "c:crops/broccoli").displayName("Broccoli").register();
    public static final DeferredItem<Item> TOMATO        = makeCrop("tomato", 2, 0.5, "c:crops/tomato").displayName("Tomato").register();
    public static final DeferredItem<Item> CORN          = makeCrop("corn", 3, 0.75, "c:crops/corn").displayName("Corn").register();
    public static final DeferredItem<Item> SWEET_PEPPER  = makeCrop("sweet_pepper", 2, 0.5, "c:crops/sweet_pepper", "c:crops/bell_pepper").displayName("Sweet Pepper").register();
    public static final DeferredItem<Item> CHILLI_PEPPER = makeCrop("chilli_pepper", 1, 0.75, "c:crops/chilli_pepper", "c:crops/chili_pepper").displayName("Chilli Pepper").register();
    public static final DeferredItem<Item> EGGPLANT      = makeCrop("eggplant", 2, 0.5, "c:crops/eggplant", "c:crops/aubergine").displayName("Eggplant").register();
    public static final DeferredItem<Item> GREEN_PEA     = makeCrop("green_pea", 1, 0.5, "c:crops/green_pea").displayName("Green Pea").register();
    public static final DeferredItem<Item> RICE_PANICLE  = ITEMS.create("rice_panicle").displayName("Rice Panicle").register();
    public static final DeferredItem<Item> PARSNIP       = makeCrop("parsnip", 3, 0.75, "c:crops/parsnip").displayName("Parsnip").register();
    public static final DeferredItem<Item> RADISH        = makeCrop("radish", 2, 0.5, "c:crops/radish").displayName("Radish").register();
    public static final DeferredItem<Item> TURNIP        = makeCrop("turnip", 3, 0.75, "c:crops/turnip").displayName("Turnip").register();
    public static final DeferredItem<Item> LEEK          = makeCrop("leek", 1, 0.5, "c:crops/leek").displayName("Leek").register();
    public static final DeferredItem<Item> LETTUCE       = makeCrop("lettuce", 1, 0.5, "c:crops/lettuce").displayName("Lettuce").register();
    public static final DeferredItem<Item> STRAWBERRY    = makeCrop("strawberry", 2, 0.5, "c:crops/strawberry", FRUITS).displayName("Strawberry").register();
    // public static final DeferredItem<Item> BLUEBERRY     = ModCrops.BLUEBERRY_BUSH.berry();
    // public static final DeferredItem<Item> GRAPE         = ModCrops.GRAPE_VINES.berry();
    public static final DeferredItem<Item> PINEAPPLE     = makeCrop("pineapple", 3, 0.5, "c:crops/pineapple", FRUITS).displayName("Pineapple").register();
    public static final DeferredItem<Item> CUCUMBER      = makeCrop("cucumber", 2, 0.25, "c:crops/cucumber").displayName("Cucumber").register();

    private ModItems() {
    }

    static void init() {
    }
}
