package org.infpancakefactory.ccb.tweaks.platform.fabric;

//? fabric {
/*import net.fabricmc.api.ModInitializer;
//? fabric && <1.19.3 {
/^import net.minecraftforge.fml.config.ModConfig;
import net.minecraftforge.api.ModLoadingContext;
^///? }
import org.infpancakefactory.ccb.tweaks.CommonEntrypoint;
import org.infpancakefactory.ccb.tweaks.auto.registry.keymapping.RegistryKeyMapping;
import org.infpancakefactory.ccb.tweaks.config.ClientConfig;
import org.infpancakefactory.ccb.tweaks.config.Config;
import org.infpancakefactory.ccb.tweaks.config.SquarefulHelperConfig;
import org.infpancakefactory.ccb.tweaks.field.keymapping.ModKeyMappings;
import org.infpancakefactory.ccb.tweaks.field.registry.FabricRegistry;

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