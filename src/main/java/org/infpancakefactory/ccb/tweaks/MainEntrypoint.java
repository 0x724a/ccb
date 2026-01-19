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
import net.neoforged.fml.ModList;
import org.infpancakefactory.ccb.tweaks.api.Platform;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.io.File;
import java.util.jar.JarFile;
import java.util.jar.Manifest;

public class MainEntrypoint {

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

}
