package org.infpancakefactory.ccb.tweaks.entry.neoforge;

//? neoforge {
/*import net.neoforged.api.distmarker.Dist;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.ModList;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.fml.loading.FMLEnvironment;
import net.neoforged.neoforge.client.gui.ConfigurationScreen;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;
import org.infpancakefactory.ccb.tweaks.CommonEntrypoint;
import net.neoforged.fml.common.Mod;
import org.infpancakefactory.ccb.tweaks.cross.registry.command.RegistryClientCommand;
import org.infpancakefactory.ccb.tweaks.cross.registry.command.RegistryCommand;
import org.infpancakefactory.ccb.tweaks.dyn.client.gui.config.OpenConfigScreen;
import org.infpancakefactory.ccb.tweaks.statics.config.ClientConfig;
import org.infpancakefactory.ccb.tweaks.statics.config.Config;
import org.infpancakefactory.ccb.tweaks.statics.config.SquarefulHelperConfig;
import org.infpancakefactory.ccb.tweaks.statics.registry.ModCommands;
import org.infpancakefactory.ccb.tweaks.statics.loader.NeoForgeRegistry;

import java.util.Objects;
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
        {
            //container.registerExtensionPoint(IConfigScreenFactory.class, ConfigurationScreen::new);
            container.registerExtensionPoint(IConfigScreenFactory.class, (x, y) -> OpenConfigScreen.open());
        }
        NeoForgeRegistry.registry(container.getEventBus());
        container.registerConfig(ModConfig.Type.COMMON, Config.CONFIG.CONFIG, CommonEntrypoint.MOD_ID + "-common.toml");
        container.registerConfig(ModConfig.Type.CLIENT, ClientConfig.CONFIG.CONFIG, CommonEntrypoint.MOD_ID + "-client.toml");
        container.registerConfig(ModConfig.Type.CLIENT, SquarefulHelperConfig.CONFIG.CONFIG, CommonEntrypoint.MOD_ID + "_squareful-client.toml");
        //CommonEntrypoint.LOG.warn(ModList.get().getModFileById(CommonEntrypoint.MOD_ID).getFile().getFilePath().toString());
    }
}
*///?}