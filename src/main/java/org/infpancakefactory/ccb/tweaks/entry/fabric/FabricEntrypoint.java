package org.infpancakefactory.ccb.tweaks.entry.fabric;

//? fabric {
/*import net.fabricmc.api.ModInitializer;
//? fabric && <1.19.3 {
/^import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.api.ModLoadingContext;
^///? }
import org.infpancakefactory.ccb.tweaks.CommonEntrypoint;
import org.infpancakefactory.ccb.tweaks.statics.config.ClientConfig;
import org.infpancakefactory.ccb.tweaks.statics.config.Config;
import org.infpancakefactory.ccb.tweaks.statics.config.SquarefulHelperConfig;
import org.infpancakefactory.ccb.tweaks.statics.loader.FabricRegistry;

import static org.infpancakefactory.ccb.tweaks.CommonEntrypoint.MOD_ID;

public class FabricEntrypoint implements ModInitializer {

    @Override
    public void onInitialize() {
        FabricRegistry.registry();
        //? fabric && <1.19.3 {
        /^ModLoadingContext.registerConfig(MOD_ID, ModConfig.Type.CLIENT, ClientConfig.CONFIG.CONFIG, MOD_ID + "-client.toml");
        ModLoadingContext.registerConfig(MOD_ID, ModConfig.Type.CLIENT, SquarefulHelperConfig.CONFIG.CONFIG, MOD_ID + "_squarefulhelper-client.toml");
        ModLoadingContext.registerConfig(MOD_ID, ModConfig.Type.COMMON, Config.CONFIG.CONFIG, MOD_ID + "-common.toml");
        ^///? }
        CommonEntrypoint.init();
    }

}
*///?}