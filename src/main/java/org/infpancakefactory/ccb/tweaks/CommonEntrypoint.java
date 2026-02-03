package org.infpancakefactory.ccb.tweaks;

//? fabric || legacyforge {
/*import org.infpancakefactory.ccb.tweaks.config.ClientConfig;
import org.infpancakefactory.ccb.tweaks.config.Config;
import org.infpancakefactory.ccb.tweaks.config.SquarefulHelperConfig;
//? >= 1.20.2 && <1.21.5
import fuzs.forgeconfigapiport.fabric.api.neoforge.v4.NeoForgeConfigRegistry;
//? >=1.21.5
//import fuzs.forgeconfigapiport.fabric.api.v5.ConfigRegistry;
*///? }

//? fabric && >=1.20.2 {

/*import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.common.ModConfigSpec;

*///? }

//? fabric && >= 1.19.3 && <1.20.2
//import fuzs.forgeconfigapiport.api.config.v2.ForgeConfigRegistry;
//? legacyforge || (fabric && <1.20.2) {
/*import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.config.ModConfig;
*///? } else if fabric && >= 1.20.2 {
/*import net.neoforged.neoforge.common.ModConfigSpec;
import net.neoforged.fml.config.ModConfig;
*///? }
//? fabric && <1.19.3
//import net.minecraftforge.api.ModLoadingContext;
import org.infpancakefactory.ccb.tweaks.api.Platform;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CommonEntrypoint {


    public static final String MOD_ID = "ccbtweaks";
    public static final Logger LOG = LoggerFactory.getLogger(MOD_ID);


    public static String MOD_MANIFEST_RELEASE_STAT = "NIGHTLY";

    public static void init() {
        LOG.info("Initializing {} on {} Platform", MOD_ID, Platform.INSTANCE.loader());
    }
    //? fabric {
    /*public static void clientInit() {
        registryCommon(MOD_ID, ModConfig.Type.CLIENT, ClientConfig.CONFIG.CONFIG, MOD_ID + "-client.toml");
        registryCommon(MOD_ID, ModConfig.Type.CLIENT, SquarefulHelperConfig.CONFIG.CONFIG, MOD_ID + "_squarefulhelper-client.toml");
        registryCommon(MOD_ID, ModConfig.Type.COMMON, Config.CONFIG.CONFIG, MOD_ID + "-common.toml");
    }
    public static void registryCommon(
            String modId,
            ModConfig.Type type,
            //? legacyforge || (<1.20.2 && fabric)
            //ForgeConfigSpec spec,
            //? neoforge || (>= 1.20.2 && fabric)
            ModConfigSpec spec,
            String fileName
    ) {
        //? fabric && >=1.20.2 && <1.21.5
        //NeoForgeConfigRegistry
        //? fabric && >=1.21.5
        //ConfigRegistry
        //? fabric && >=1.19.3 && <1.20.2
        //ForgeConfigRegistry
        //? fabric && >=1.19.3
                //.INSTANCE.register(modId, type, spec, fileName);
    }*///? }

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
