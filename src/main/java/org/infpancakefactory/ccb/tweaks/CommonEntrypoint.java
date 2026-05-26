package org.infpancakefactory.ccb.tweaks;

//? fabric || legacyforge {
/*import org.infpancakefactory.ccb.tweaks.statics.config.ClientConfig;
import org.infpancakefactory.ccb.tweaks.statics.config.Config;
import org.infpancakefactory.ccb.tweaks.statics.config.SquarefulHelperConfig;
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
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CommonEntrypoint {


    public static final String MOD_ID = "ccbtweaks";
    public static final Logger LOG = LoggerFactory.getLogger(MOD_ID);

    public static void init() {
        LOG.info("Initializing {} on {} Platform, Client side: {}", MOD_ID, Platform.INSTANCE.loader(), Platform.INSTANCE.isClientSide());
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
            ForgeConfigSpec spec,
            //? neoforge || (>= 1.20.2 && fabric)
            //ModConfigSpec spec,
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
}
