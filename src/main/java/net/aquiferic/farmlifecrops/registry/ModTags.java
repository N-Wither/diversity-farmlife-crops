package net.aquiferic.farmlifecrops.registry;

import net.aquiferic.diversitycore.util.QS;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public final class ModTags {
    static final String SEED_BAG_REWARDS_ID = "farmlifecrops:seed_bag_rewards";

    public static final TagKey<Item> SEED_BAG_REWARDS = QS.itt(SEED_BAG_REWARDS_ID);
    public static final TagKey<Block> GRAPE_PLANTABLE = QS.blt("farmlifecrops:grape_plantable");
    public static final TagKey<Block> GRAPE_VINES = QS.blt("farmlifecrops:grape_vines");
    public static final TagKey<Block> TRELLIS_PLANTABLE = QS.blt("farmlifecrops:trellis_plantable");
    public static final TagKey<Block> TRELLIS_SUPPORTS = QS.blt("farmlifecrops:trellis_supports");
    public static final TagKey<Block> TRELLIS_VINES = QS.blt("farmlifecrops:trellis_vines");
    public static final TagKey<Block> KIWIFRUIT_VINES = QS.blt("farmlifecrops:kiwifruit_vines");
    public static final TagKey<Item> GRAPES = QS.itt("c:crops/grape");
    public static final TagKey<Item> KIWIFRUIT = QS.itt("c:crops/kiwifruit");
    public static final TagKey<Block> VANILLA_PLANTABLE = QS.blt("farmlifecrops:vanilla_plantable");
    public static final TagKey<Block> PASSION_FRUIT_PLANTABLE = QS.blt("farmlifecrops:passion_fruit_plantable");
    public static final TagKey<Block> DRAGON_FRUIT_PLANTABLE = QS.blt("farmlifecrops:dragon_fruit_plantable");

    public static void init() {
        var tags = ModRegistries.CONTENT.tags();
        tags.item("c:crops/rice_panicle").add(ModItems.RICE_PANICLE.getId().toString()).addOptional("farmersdelight:rice_panicle");
        tags.item("c:crops").add(ModItems.RICE_PANICLE.getId().toString());
        tags.block(VANILLA_PLANTABLE).addTag("minecraft:logs");
        tags.block(PASSION_FRUIT_PLANTABLE).addTag("minecraft:logs");
        tags.block("diversitycore:wrench_rotatable").add(ModBlocks.GRAPE_TRELLIS_ITEM.getId().toString());
        tags.block("minecraft:logs").add(ModBlocks.BANANA_STEM.getId().toString());
        tags.block(DRAGON_FRUIT_PLANTABLE).addTag("minecraft:logs", "c:sandstone/blocks");
    }
}
