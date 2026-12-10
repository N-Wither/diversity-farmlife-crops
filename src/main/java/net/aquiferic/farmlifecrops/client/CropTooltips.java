package net.aquiferic.farmlifecrops.client;

import net.aquiferic.diversitycore.api.tooltip.ItemTooltips;
import net.aquiferic.farmlifecrops.FarmLifeCrops;
import net.aquiferic.farmlifecrops.registry.ModBlocks;
import net.minecraft.ChatFormatting;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.fml.event.lifecycle.FMLClientSetupEvent;

@EventBusSubscriber(modid = FarmLifeCrops.MODID, value = Dist.CLIENT)
public final class CropTooltips {
    private CropTooltips() {}

    @SubscribeEvent
    public static void onClientSetup(FMLClientSetupEvent event) {
        event.enqueueWork(() -> {
            add("Brassica oleracea", "cabbage", "cabbage_seeds", "red_cabbage", "red_cabbage_seeds", "cauliflower", "cauliflower_seeds", "broccoli", "broccoli_seeds");
            add("Solanum lycopersicum", "tomato", "tomato_seeds");
            add("Allium sativum", "garlic");
            add("Zea mays", "corn", "corn_seeds");
            add("Capsicum annuum", "sweet_pepper", "sweet_pepper_seeds", "chilli_pepper", "chilli_pepper_seeds");
            add("Solanum melongena", "eggplant", "eggplant_seeds");
            add("Allium cepa", "onion");
            add("Pisum sativum", "green_pea", "green_pea_seeds");
            add("Oryza sativa", "rice_panicle", "rice_seeds");
            add("Pastinaca sativa", "parsnip", "parsnip_seeds");
            add("Raphanus sativus", "radish", "radish_seeds");
            add("Brassica rapa", "turnip", "turnip_seeds");
            add("Vaccinium corymbosum", "blueberry");
            add("Lactuca sativa", "lettuce", "lettuce_seeds");
            add("Zingiber officinale", "ginger");
            add("Fragaria × ananassa", "strawberry", "strawberry_seeds");
            add("Allium ampeloprasum", "leek", "leek_seeds");
            add("Vaccinium macrocarpon", "cranberry");
            add("Vitis vinifera", "grape");
            add("Ananas comosus", "pineapple", "pineapple_seeds");
            add("Cucumis sativus", "cucumber", "cucumber_seeds");
            add("Vanilla planifolia", "vanilla", "vanilla_vines");
            add("Passiflora edulis", "passion_fruit", "passion_fruit_vines");
            add("Actinidia chinensis", "kiwifruit");
            add("Prunus avium", "cherry", "cherry_sapling");
            add("Citrus × limon", "lemon", "lemon_sapling");
            add("Malus domestica", "apple_sapling");
            add("Mangifera indica", "mango", "mango_sapling");
            add("Musa acuminata", "banana", "banana_sapling");
            add("Cocos nucifera", "coconut", "coconut_sapling");
            add("Prunus persica", "peach", "peach_sapling");
            add("Citrus × aurantium", "orange", "orange_sapling");
            add("Camellia sinensis", "tea_leaves", "tea_seeds");
            add("Selenicereus undatus", "dragon_fruit", "dragon_fruit_vines");
            add("Glycine max", "soybean", "edamame");
            var trellis = ModBlocks.GRAPE_TRELLIS_ITEM.getId();
            ItemTooltips.add(trellis, Component.translatable("tooltip.farmlifecrops.grape_trellis.plant").withStyle(ChatFormatting.GRAY));
            ItemTooltips.add(trellis, Component.translatable("tooltip.farmlifecrops.grape_trellis.cut").withStyle(ChatFormatting.GRAY));
        });
    }

    private static void add(String scientificName, String... itemPaths) {
        Component text = Component.literal(scientificName).withStyle(ChatFormatting.GRAY, ChatFormatting.ITALIC);
        for (String path : itemPaths) {
            ItemTooltips.add(Identifier.fromNamespaceAndPath(FarmLifeCrops.MODID, path), text);
        }
    }
}
