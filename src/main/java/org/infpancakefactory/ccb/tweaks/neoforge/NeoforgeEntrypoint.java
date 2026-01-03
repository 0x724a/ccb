package org.infpancakefactory.ccb.tweaks.neoforge;

//? neoforge {
/*import net.neoforged.fml.ModContainer;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import org.infpancakefactory.ccb.tweaks.MainEntrypoint;
import net.neoforged.fml.common.Mod;
import org.infpancakefactory.ccb.tweaks.config.ClientConfig;
import org.infpancakefactory.ccb.tweaks.config.Config;
import org.infpancakefactory.ccb.tweaks.config.SquarefulHelperConfig;

@Mod(MainEntrypoint.MOD_ID)
public class NeoforgeEntrypoint {

    public NeoforgeEntrypoint(ModContainer container) {
        MainEntrypoint.init();
        container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
        container.registerConfig(ModConfig.Type.COMMON, Config.CONFIG.CONFIG, MainEntrypoint.MOD_ID + "-common.toml");
        container.registerConfig(ModConfig.Type.CLIENT, ClientConfig.CONFIG.CONFIG, MainEntrypoint.MOD_ID + "-client.toml");
        container.registerConfig(ModConfig.Type.CLIENT, SquarefulHelperConfig.CONFIG.CONFIG, MainEntrypoint.MOD_ID + "_squareful-client.toml");
    }

}
*///?}