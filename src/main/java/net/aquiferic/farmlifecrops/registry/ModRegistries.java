package net.aquiferic.farmlifecrops.registry;

import net.aquiferic.diversitycore.api.recipe.RecipeRegistry;
import net.aquiferic.diversitycore.api.registry.ContentRegistry;
import net.aquiferic.farmlifecrops.FarmLifeCrops;
import net.aquiferic.farmlifecrops.worldgen.BerryBushBiomeModifier;
import net.aquiferic.farmlifecrops.worldgen.FruitTreeBiomeModifier;
import net.aquiferic.farmlifecrops.worldgen.BananaFoliagePlacer;
import net.aquiferic.farmlifecrops.worldgen.PalmFoliagePlacer;
import net.aquiferic.farmlifecrops.worldgen.FruitTreeChanceFilter;
import net.aquiferic.farmlifecrops.worldgen.VineWorldgen;
import net.aquiferic.farmlifecrops.worldgen.WildTeaBushFeature;
import net.neoforged.bus.api.IEventBus;

public final class ModRegistries {
    public static final ContentRegistry CONTENT = new ContentRegistry(FarmLifeCrops.MODID);
    public static final RecipeRegistry RECIPES = new RecipeRegistry(FarmLifeCrops.MODID);

    private ModRegistries() {
    }

    public static void register(IEventBus bus) {
        // Load all declarations before binding the content registry.
        ModItems.init();
        ModTags.init();
        ModCrops.init();
        ModCreativeTabs.init();
        ModRecipes.init();
        RECIPES.freeze();
        ModBlocks.register(bus);
        CONTENT.register(bus);
        BananaFoliagePlacer.register(bus);
        PalmFoliagePlacer.register(bus);
        ModCreativeTabs.TABS.register(bus);
        BerryBushBiomeModifier.register(bus);
        WildTeaBushFeature.register(bus);
        FruitTreeChanceFilter.register(bus);
        FruitTreeBiomeModifier.register(bus);
        VineWorldgen.register(bus);
    }
}
