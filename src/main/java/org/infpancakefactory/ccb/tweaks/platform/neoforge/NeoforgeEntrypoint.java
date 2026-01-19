package org.infpancakefactory.ccb.tweaks.platform.neoforge;

//? neoforge {
import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import org.infpancakefactory.ccb.tweaks.MainEntrypoint;
import net.neoforged.fml.common.Mod;
import org.infpancakefactory.ccb.tweaks.config.ClientConfig;
import org.infpancakefactory.ccb.tweaks.config.Config;
import org.infpancakefactory.ccb.tweaks.config.SquarefulHelperConfig;

import java.io.File;
import java.util.jar.JarFile;
import java.util.jar.Manifest;

@Mod(MainEntrypoint.MOD_ID)
public class NeoforgeEntrypoint {

    public NeoforgeEntrypoint(ModContainer container) {
        MainEntrypoint.init();
        if (FMLEnvironment.dist == Dist.CLIENT)
            container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
        container.registerConfig(ModConfig.Type.COMMON, Config.CONFIG.CONFIG, MainEntrypoint.MOD_ID + "-common.toml");
        container.registerConfig(ModConfig.Type.CLIENT, ClientConfig.CONFIG.CONFIG, MainEntrypoint.MOD_ID + "-client.toml");
        container.registerConfig(ModConfig.Type.CLIENT, SquarefulHelperConfig.CONFIG.CONFIG, MainEntrypoint.MOD_ID + "_squareful-client.toml");

        try (JarFile jar = new JarFile(new File(ModList.get().getModFileById(MainEntrypoint.MOD_ID).getFile().getFilePath().toUri()))) {
            Manifest manifest = jar.getManifest();
            MainEntrypoint.MOD_MANIFEST_RELEASE_STAT = manifest.getMainAttributes().getValue("ReleaseStat");
        } catch (Throwable ignored) {}
    }

}
//?}