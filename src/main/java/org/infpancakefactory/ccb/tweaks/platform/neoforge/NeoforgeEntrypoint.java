package org.infpancakefactory.ccb.tweaks.platform.neoforge;

//? neoforge {
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import org.infpancakefactory.ccb.tweaks.CommonEntrypoint;
import net.neoforged.fml.common.Mod;
import org.infpancakefactory.ccb.tweaks.config.ClientConfig;
import org.infpancakefactory.ccb.tweaks.config.Config;
import org.infpancakefactory.ccb.tweaks.config.SquarefulHelperConfig;

import java.util.jar.JarFile;
import java.util.jar.Manifest;

@Mod(CommonEntrypoint.MOD_ID)
public class NeoforgeEntrypoint {

    public NeoforgeEntrypoint(ModContainer container) {
        CommonEntrypoint.init();
        //? < 1.21.11
        if (FMLEnvironment.dist == Dist.CLIENT)
        //? >= 1.21.11
        //if (FMLEnvironment.getDist() == Dist.CLIENT)
            container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
        container.registerConfig(ModConfig.Type.COMMON, Config.CONFIG.CONFIG, CommonEntrypoint.MOD_ID + "-common.toml");
        container.registerConfig(ModConfig.Type.CLIENT, ClientConfig.CONFIG.CONFIG, CommonEntrypoint.MOD_ID + "-client.toml");
        container.registerConfig(ModConfig.Type.CLIENT, SquarefulHelperConfig.CONFIG.CONFIG, CommonEntrypoint.MOD_ID + "_squareful-client.toml");
        //CommonEntrypoint.LOG.warn(ModList.get().getModFileById(CommonEntrypoint.MOD_ID).getFile().getFilePath().toString());
    }
}
//?}