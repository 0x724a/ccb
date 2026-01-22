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
import java.util.Objects;
import java.util.jar.JarFile;
import java.util.jar.Manifest;

@Mod(MainEntrypoint.MOD_ID)
public class NeoforgeEntrypoint {

    public NeoforgeEntrypoint(ModContainer container) {
        MainEntrypoint.init();
        //? < 1.21.11
        if (FMLEnvironment.dist == Dist.CLIENT)
        //? >= 1.21.11
        //if (FMLEnvironment.getDist() == Dist.CLIENT)
            container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
        container.registerConfig(ModConfig.Type.COMMON, Config.CONFIG.CONFIG, MainEntrypoint.MOD_ID + "-common.toml");
        container.registerConfig(ModConfig.Type.CLIENT, ClientConfig.CONFIG.CONFIG, MainEntrypoint.MOD_ID + "-client.toml");
        container.registerConfig(ModConfig.Type.CLIENT, SquarefulHelperConfig.CONFIG.CONFIG, MainEntrypoint.MOD_ID + "_squareful-client.toml");
        //MainEntrypoint.LOG.warn(ModList.get().getModFileById(MainEntrypoint.MOD_ID).getFile().getFilePath().toString());
        //? < 1.21.11
        if (FMLEnvironment.production) {
        //? >= 1.21.11
        //if (FMLEnvironment.isProduction()) {
            try (
                    JarFile jar = new JarFile(ModList.get().getModFileById(MainEntrypoint.MOD_ID).getFile().getFilePath().toFile())
            ) {
                Manifest manifest = jar.getManifest();
                MainEntrypoint.MOD_MANIFEST_RELEASE_STAT = manifest.getMainAttributes().getValue("ReleaseStat");
            } catch (Throwable ignored) {
                MainEntrypoint.MOD_MANIFEST_RELEASE_STAT = "UNSAFE_VERSION";
            } finally {
                switch (MainEntrypoint.MOD_MANIFEST_RELEASE_STAT) {
                    case "STABLE":
                        MainEntrypoint.LOG.info("CCB Tweaks is now OFFICIAL STABLE build!");
                        break;
                    case "NIGHTLY":
                    case "NIGHTLY_BUILD":
                        MainEntrypoint.LOG.warn("CCB Tweaks is now OFFICIAL NIGHTLY build!");
                        break;
                    case "UNSTABLE":
                        MainEntrypoint.LOG.warn("CCB Tweaks is now LOCAL build!");
                        break;
                    default:
                        MainEntrypoint.LOG.error("You CCB Tweaks is now run as UNOFFICIAL and UNSAFE BUILD!");
                        break;
                }
            }
        } else {
            MainEntrypoint.MOD_MANIFEST_RELEASE_STAT = "DEVELOPMENT";
            MainEntrypoint.LOG.warn("Now Stat: " + MainEntrypoint.MOD_MANIFEST_RELEASE_STAT);
        }
    }
}
//?}