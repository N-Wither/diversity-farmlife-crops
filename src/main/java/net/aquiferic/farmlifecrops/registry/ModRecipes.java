package net.aquiferic.farmlifecrops.registry;

import net.minecraft.tags.ItemTags;

public class ModRecipes {
    private ModRecipes() {}
    static void init() {
        var recipes = ModRegistries.RECIPES;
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
    }
}
