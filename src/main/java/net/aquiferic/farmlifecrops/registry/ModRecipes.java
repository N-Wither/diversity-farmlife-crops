package net.aquiferic.farmlifecrops.registry;

import net.minecraft.tags.ItemTags;
import net.minecraft.world.item.Items;

public class ModRecipes {
    private ModRecipes() {}
    static void init() {
        var recipes = ModRegistries.RECIPES;
        recipes.shaped("seed_bag", ModItems.SEED_BAG)
                .pattern("SSS", "SPS", "SSS")
                .define('S', "#c:seeds")
                .define('P', Items.PAPER)
                .register();
        recipes.shaped("grape_trellis", ModBlocks.GRAPE_TRELLIS_ITEM)
                .pattern("L L", " L ", "L L")
                .define('L', ItemTags.LOGS)
                .count(6)
                .register();
        recipes.shapeless("corn_kernel", "farmlifecrops:corn_seeds").count(3).requires("#c:crops/corn").register();
        // recipes.shapeless("cabbage_seeds", "farmlifecrops:cabbage_seeds").count(2).requires("#c:crops/cabbage").register();
        recipes.shapeless("tomato_seeds", "farmlifecrops:tomato_seeds").count(3).requires("#c:crops/tomato").register();
        recipes.shapeless("sweet_pepper_seeds", "farmlifecrops:sweet_pepper_seeds").count(3).requires("#c:crops/sweet_pepper").register();
        recipes.shapeless("chilli_pepper_seeds", "farmlifecrops:chilli_pepper_seeds").count(3).requires("#c:crops/chilli_pepper").register();
        recipes.shapeless("eggplant_seeds", "farmlifecrops:eggplant_seeds").count(3).requires("#c:crops/eggplant").register();
        recipes.shapeless("rice", "farmlifecrops:rice_seeds").count(1).requires("#c:crops/rice_panicle").register();
        recipes.shapeless("pineapple_shoot", "farmlifecrops:pineapple_seeds").count(1).requires("#c:crops/pineapple").register();
        recipes.shapeless("cucumber_seeds", "farmlifecrops:cucumber_seeds").count(3).requires("#c:crops/cucumber").register();
        recipes.shapeless("strawberry_seeds", "farmlifecrops:strawberry_seeds").count(2).requires("#c:crops/strawberry").register();
        recipes.shapeless("apple_sapling", "farmlifecrops:apple_sapling").count(1).requires("#minecraft:saplings").requires("minecraft:apple").requires("minecraft:apple").register();
        recipes.shapeless("cherry_sapling", "farmlifecrops:cherry_sapling").count(1).requires("#minecraft:saplings").requires("#c:crops/cherry").requires("#c:crops/cherry").register();
        recipes.shapeless("lemon_sapling", "farmlifecrops:lemon_sapling").count(1).requires("#minecraft:saplings").requires("#c:crops/lemon").requires("#c:crops/lemon").register();
        recipes.shapeless("mango_sapling", "farmlifecrops:mango_sapling").count(1).requires("#minecraft:saplings").requires("#c:crops/mango").requires("#c:crops/mango").register();
        recipes.shapeless("banana_sapling", "farmlifecrops:banana_sapling").count(1).requires("#minecraft:saplings").requires("#c:crops/banana").requires("#c:crops/banana").register();
        recipes.shapeless("coconut_sapling", "farmlifecrops:coconut_sapling").count(1).requires("#minecraft:saplings").requires("#c:crops/coconut").requires("#c:crops/coconut").register();
        recipes.shapeless("peach_sapling", "farmlifecrops:peach_sapling").count(1).requires("#minecraft:saplings").requires("#c:crops/peach").requires("#c:crops/peach").register();
        recipes.shapeless("orange_sapling", "farmlifecrops:orange_sapling").count(1).requires("#minecraft:saplings").requires("#c:crops/orange").requires("#c:crops/orange").register();
    }
}
