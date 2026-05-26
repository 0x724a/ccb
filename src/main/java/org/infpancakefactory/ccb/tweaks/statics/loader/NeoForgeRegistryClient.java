package org.infpancakefactory.ccb.tweaks.statics.loader;
//? neoforge {
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.ModContainer;
import net.neoforged.neoforge.client.gui.IConfigScreenFactory;
import net.neoforged.neoforge.common.NeoForge;
import org.infpancakefactory.ccb.tweaks.dyn.client.gui.config.OpenConfigScreen;
import org.infpancakefactory.ccb.tweaks.statics.event.ModClientTickEvents;
import org.infpancakefactory.ccb.tweaks.statics.event.ModScreenEventKeyPressed;
import org.infpancakefactory.ccb.tweaks.statics.registry.ModCommands;
import org.infpancakefactory.ccb.tweaks.statics.registry.ModKeyMappings;

public class NeoForgeRegistryClient {
    public static void regClient(ModContainer container, IEventBus bus) {
        NeoForge.EVENT_BUS.register(ModCommands.clientRegister);
        container.registerExtensionPoint(IConfigScreenFactory.class, (x, y) -> OpenConfigScreen.open());
        bus.register(ModKeyMappings.registryKeyMapping);
        ModClientTickEvents.INSTANCE.registry(NeoForge.EVENT_BUS);
        ModScreenEventKeyPressed.INSTANCE.registry(NeoForge.EVENT_BUS);
    }
}
//? }