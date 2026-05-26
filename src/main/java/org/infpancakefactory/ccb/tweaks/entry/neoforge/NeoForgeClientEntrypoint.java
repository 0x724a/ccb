package org.infpancakefactory.ccb.tweaks.entry.neoforge;
//? neoforge {
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.fml.common.Mod;
import net.neoforged.fml.config.ModConfig;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import org.infpancakefactory.ccb.tweaks.CommonEntrypoint;
import org.infpancakefactory.ccb.tweaks.Platform;
import org.infpancakefactory.ccb.tweaks.dyn.client.gui.config.OpenConfigScreen;
import org.infpancakefactory.ccb.tweaks.statics.config.ClientConfig;
import org.infpancakefactory.ccb.tweaks.statics.config.SquarefulHelperConfig;
import org.infpancakefactory.ccb.tweaks.statics.loader.NeoForgeRegistry;
import org.infpancakefactory.ccb.tweaks.statics.loader.NeoForgeRegistryClient;

@Mod(value = CommonEntrypoint.MOD_ID, dist = Dist.CLIENT)
public class NeoForgeClientEntrypoint {
    public NeoForgeClientEntrypoint(ModContainer container, IEventBus bus) {
        container.registerExtensionPoint(IConfigScreenFactory.class, (x, y) -> OpenConfigScreen.open());
        container.registerConfig(ModConfig.Type.CLIENT, ClientConfig.CONFIG.CONFIG, CommonEntrypoint.MOD_ID + "-client.toml");
        container.registerConfig(ModConfig.Type.CLIENT, SquarefulHelperConfig.CONFIG.CONFIG, CommonEntrypoint.MOD_ID + "_squareful-client.toml");
        NeoForgeRegistryClient.regClient(container, bus);
    }
}
//? }