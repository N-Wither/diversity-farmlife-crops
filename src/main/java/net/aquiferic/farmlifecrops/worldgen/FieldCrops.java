package net.aquiferic.farmlifecrops.worldgen;

import com.mojang.serialization.MapCodec;
import java.util.List;
import java.util.Set;
import net.aquiferic.diversitycore.api.registry.SimpleCropEntry;
import net.aquiferic.farmlifecrops.registry.ModCrops;
import net.aquiferic.farmlifecrops.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.resources.Identifier;
import net.minecraft.world.level.LevelReader;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessor;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureTemplate.StructureBlockInfo;
import net.minecraft.world.level.storage.loot.LootPool;
import net.minecraft.world.level.storage.loot.entries.LootItem;
import net.minecraft.world.level.storage.loot.functions.SetItemCountFunction;
import net.minecraft.world.level.storage.loot.predicates.LootItemRandomChanceCondition;
import net.minecraft.world.level.storage.loot.providers.number.ints.ContextIntProviders;
import net.neoforged.neoforge.event.LootTableLoadEvent;

public enum FieldCrops implements StructureProcessor {
    INSTANCE;

    private static final List<SimpleCropEntry> CROPS = List.of(ModCrops.GARLIC, ModCrops.ONION, ModCrops.GINGER, ModCrops.SOYBEAN);
    private static final Set<String> FARMS = Set.of("farm_plains", "farm_desert", "farm_savanna", "farm_taiga", "farm_snowy");
    private static final MapCodec<FieldCrops> CODEC = MapCodec.unit(INSTANCE);

    public static boolean contains(BlockState state) {
        for (var crop : CROPS) {
            if (state.is(crop.block().get())) return true;
        }
        return false;
    }

    public static boolean isFarm(Identifier id) {
        return id.getNamespace().equals("minecraft") && FARMS.contains(id.getPath());
    }

    @Override
    public MapCodec<FieldCrops> codec() {
        return CODEC;
    }

    @Override
    public StructureBlockInfo process(LevelReader level, BlockPos origin, BlockPos reference, StructureBlockInfo original,
            StructureBlockInfo current, StructurePlaceSettings settings, StructureTemplate template) {
        var state = current.state();
        if (!state.is(Blocks.WHEAT) && !state.is(Blocks.CARROTS) && !state.is(Blocks.POTATOES) && !state.is(Blocks.BEETROOTS)) {
            return current;
        }
        // Use a separate position seed from vanilla farm rules.
        var random = settings.getRandom(current.pos().above());
        if (random.nextFloat() >= 0.2F) return current;
        var crop = CROPS.get(random.nextInt(CROPS.size())).block().get();
        var source = (CropBlock) state.getBlock();
        int age = source.getAge(state) * crop.getMaxAge() / source.getMaxAge();
        return new StructureBlockInfo(current.pos(), crop.getStateForAge(age), current.nbt());
    }

    public static void addVillageLoot(LootTableLoadEvent event) {
        var id = event.getName();
        if (!id.getNamespace().equals("minecraft") || !id.getPath().startsWith("chests/village/")) return;
        var pool = LootPool.lootPool().name("farmlifecrops:field_crops")
            .setRolls(ContextIntProviders.exactly(1))
            .when(LootItemRandomChanceCondition.randomChance(0.25F));
        for (var crop : CROPS) {
            pool.add(LootItem.lootTableItem(crop.block().get().asItem())
                .apply(SetItemCountFunction.setCount(ContextIntProviders.between(1, 3))));
        }
        event.getTable().addPool(pool.build());
        if (id.getPath().endsWith("_house")) {
            event.getTable().addPool(LootPool.lootPool().name("farmlifecrops:seed_bag")
                .setRolls(ContextIntProviders.exactly(1))
                .when(LootItemRandomChanceCondition.randomChance(0.15F))
                .add(LootItem.lootTableItem(ModItems.SEED_BAG.get()))
                .build());
        }
    }
}
