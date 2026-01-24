package org.infpancakefactory.ccb.tweaks;

//? fabric {

/*//? <1.21.5
import fuzs.forgeconfigapiport.fabric.api.neoforge.v4.NeoForgeConfigRegistry;
//? >=1.21.5
//import fuzs.forgeconfigapiport.fabric.api.v5.ConfigRegistry;
import net.neoforged.fml.config.ModConfig;
import org.infpancakefactory.ccb.tweaks.config.ClientConfig;
import org.infpancakefactory.ccb.tweaks.config.Config;
import org.infpancakefactory.ccb.tweaks.config.SquarefulHelperConfig;
*///? }
import net.neoforged.fml.loading.FMLEnvironment;
import org.infpancakefactory.ccb.tweaks.api.Platform;
import org.infpancakefactory.ccb.tweaks.config.ClientConfig;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CommonEntrypoint {

    public static final String MOD_ID = "ccbtweaks";
    public static final Logger LOG = LoggerFactory.getLogger(MOD_ID);

    public static String MOD_MANIFEST_RELEASE_STAT = "NIGHTLY";

    public static void init() {
        LOG.info("Initializing {} on {} Platform", MOD_ID, Platform.INSTANCE.loader());
    }
    public static void clientInit() {
        //? fabric && <1.21.5 {
        /*NeoForgeConfigRegistry.INSTANCE.register(MOD_ID, ModConfig.Type.CLIENT, ClientConfig.CONFIG.CONFIG, MOD_ID + "-client.toml");
        NeoForgeConfigRegistry.INSTANCE.register(MOD_ID, ModConfig.Type.CLIENT, SquarefulHelperConfig.CONFIG.CONFIG, MOD_ID + "_squarefulhelper-client.toml");
        NeoForgeConfigRegistry.INSTANCE.register(MOD_ID, ModConfig.Type.COMMON, Config.CONFIG.CONFIG, MOD_ID + "-common.toml");
        *///? } else fabric && >=1.21.5 {
        /*ConfigRegistry.INSTANCE.register(MOD_ID, ModConfig.Type.CLIENT, ClientConfig.CONFIG.CONFIG, MOD_ID + "-client.toml");
        ConfigRegistry.INSTANCE.register(MOD_ID, ModConfig.Type.CLIENT, SquarefulHelperConfig.CONFIG.CONFIG, MOD_ID + "_squarefulhelper-client.toml");
        ConfigRegistry.INSTANCE.register(MOD_ID, ModConfig.Type.COMMON, Config.CONFIG.CONFIG, MOD_ID + "-common.toml");
        *///? }
    }
    /// < 1.21.11
        //if (FMLEnvironment.production) {
        /// >= 1.21.11
        //if (FMLEnvironment.isProduction()) {
//            try (
//                    JarFile jar = new JarFile(ModList.get().getModFileById(CommonEntrypoint.MOD_ID).getFile().getFilePath().toFile())
//            ) {
//                Manifest manifest = jar.getManifest();
//                CommonEntrypoint.MOD_MANIFEST_RELEASE_STAT = manifest.getMainAttributes().getValue("ReleaseStat");
//            } catch (Throwable ignored) {
//                CommonEntrypoint.MOD_MANIFEST_RELEASE_STAT = "UNSAFE_VERSION";
//            } finally {
//                switch (CommonEntrypoint.MOD_MANIFEST_RELEASE_STAT) {
//                    case "STABLE":
//                        CommonEntrypoint.LOG.info("CCB Tweaks is now OFFICIAL STABLE build!");
//                        break;
//                    case "NIGHTLY":
//                    case "NIGHTLY_BUILD":
//                        CommonEntrypoint.LOG.warn("CCB Tweaks is now OFFICIAL NIGHTLY build!");
//                        break;
//                    case "UNSTABLE":
//                        CommonEntrypoint.LOG.warn("CCB Tweaks is now LOCAL build!");
//                        break;
//                    default:
//                        CommonEntrypoint.LOG.error("You CCB Tweaks is now run as UNOFFICIAL and UNSAFE BUILD!");
//                        break;
//                }
//            }
//        CommonEntrypoint.MOD_MANIFEST_RELEASE_STAT = "PRODUCTION";
//    } else {
//        CommonEntrypoint.MOD_MANIFEST_RELEASE_STAT = "DEVELOPMENT";
//        CommonEntrypoint.LOG.warn("Now Stat: " + CommonEntrypoint.MOD_MANIFEST_RELEASE_STAT);
//    }

}
