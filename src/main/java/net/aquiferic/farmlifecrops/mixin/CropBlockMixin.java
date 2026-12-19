package net.aquiferic.farmlifecrops.mixin;

import net.aquiferic.farmlifecrops.worldgen.FieldCrops;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import net.minecraft.core.BlockPos;
import net.minecraft.world.level.LevelReader;
import net.minecraft.server.level.WorldGenRegion;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.CropBlock;
import net.minecraft.world.level.block.state.BlockState;

@Mixin(CropBlock.class)
abstract class CropBlockMixin {
    @Inject(method = "canSurvive", at = @At("RETURN"), cancellable = true)
    private void allowWildCrop(BlockState state, LevelReader level, BlockPos pos, CallbackInfoReturnable<Boolean> result) {
        if (!result.getReturnValue() && FieldCrops.contains(state)
                && level.getBlockState(pos.below()).is(Blocks.GRASS_BLOCK)
                // Terrain decoration runs before the lighting pass.
                && (level instanceof WorldGenRegion || CropBlock.hasSufficientLight(level, pos))) {
            result.setReturnValue(true);
        }
    }
}
