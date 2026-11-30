package net.aquiferic.farmlifecrops.content.item;

import net.aquiferic.farmlifecrops.registry.ModTags;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.Prediction;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.Level;

public final class SeedBagItem extends Item {
    private static final int SEED_COUNT = 6;

    public SeedBagItem(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        if (level.isClientSide()) {
            return InteractionResult.SUCCESS_SERVER;
        }

        var seeds = BuiltInRegistries.ITEM.get(ModTags.SEED_BAG_REWARDS).orElse(null);
        if (seeds == null || seeds.size() == 0) {
            return InteractionResult.FAIL;
        }

        player.getItemInHand(hand).shrink(1);
        for (int i = 0; i < SEED_COUNT; i++) {
            var seed = seeds.get(level.getRandom().nextInt(seeds.size()));
            player.getInventory().placeItemBackInInventory(new ItemStack(seed.value()), Prediction.SERVER_ONLY);
        }
        level.playSound(null, player, SoundEvents.BUNDLE_REMOVE_ONE, SoundSource.PLAYERS, 1.0F, 1.0F);
        return InteractionResult.SUCCESS_SERVER;
    }
}
