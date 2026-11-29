package net.aquiferic.farmlifecrops.registry;

import net.aquiferic.diversitycore.util.QS;
import net.minecraft.tags.TagKey;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;

public final class ModTags {
    public static final TagKey<Block> GRAPE_PLANTABLE = QS.blt("farmlifecrops:grape_plantable");
    public static final TagKey<Block> GRAPE_VINES = QS.blt("farmlifecrops:grape_vines");
    public static final TagKey<Item> GRAPES = QS.itt("c:crops/grape");

    public static void init() {
        var tags = ModRegistries.CONTENT.tags();
        tags.item("c:crops/rice_panicle").add(ModItems.RICE_PANICLE.getId().toString()).addOptional("farmersdelight:rice_panicle");
        tags.item("c:crops").add(ModItems.RICE_PANICLE.getId().toString());
    }
}
