package net.aquiferic.farmlifecrops;

import net.aquiferic.farmlifecrops.config.WorldgenConfig;
import net.aquiferic.farmlifecrops.registry.ModRegistries;
import net.aquiferic.farmlifecrops.worldgen.FieldCrops;
import net.neoforged.neoforge.common.NeoForge;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;

@Mod(FarmLifeCrops.MODID)
public final class FarmLifeCrops {
    public static final String MODID = "farmlifecrops";

    public FarmLifeCrops(IEventBus modEventBus, ModContainer container) {
        // Keep the existing file so upgrades retain the instance's world generation settings.
        container.registerConfig(ModConfig.Type.LOCAL, WorldgenConfig.SPEC, "farmlifecrops-synced.toml");
        ModRegistries.register(modEventBus);
        NeoForge.EVENT_BUS.addListener(FieldCrops::addVillageLoot);
    }
}
