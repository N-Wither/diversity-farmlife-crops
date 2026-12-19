package net.aquiferic.farmlifecrops.mixin;

import net.aquiferic.farmlifecrops.worldgen.FieldCrops;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;
import net.minecraft.core.Holder;
import net.minecraft.world.level.levelgen.structure.pools.SinglePoolElement;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructurePlaceSettings;
import net.minecraft.world.level.levelgen.structure.templatesystem.StructureProcessorList;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(SinglePoolElement.class)
abstract class SinglePoolElementMixin {
    @Shadow @Final protected Holder<StructureProcessorList> processors;

    @Inject(method = "getSettings", at = @At("RETURN"))
    private void addVillageCrops(CallbackInfoReturnable<StructurePlaceSettings> result) {
        if (processors.unwrapKey().filter(key -> FieldCrops.isFarm(key.identifier())).isPresent()) {
            result.getReturnValue().addProcessor(FieldCrops.INSTANCE);
        }
    }
}
