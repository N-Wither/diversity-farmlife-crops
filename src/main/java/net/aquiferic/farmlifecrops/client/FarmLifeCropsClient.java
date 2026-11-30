package net.aquiferic.farmlifecrops.client;

import net.aquiferic.farmlifecrops.FarmLifeCrops;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;

@Mod(value = FarmLifeCrops.MODID, dist = Dist.CLIENT)
public final class FarmLifeCropsClient {
    public FarmLifeCropsClient(ModContainer container) {
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
    }
}
