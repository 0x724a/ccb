package org.infpancakefactory.ccb.tweaks.statics.loader;

//? neoforge {
/*import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.NeoForge;
import org.infpancakefactory.ccb.tweaks.Platform;
import org.infpancakefactory.ccb.tweaks.statics.registry.*;
import org.infpancakefactory.ccb.tweaks.statics.event.*;

public class NeoForgeRegistry {
    public static void registry (IEventBus bus) {
        if (Platform.INSTANCE.isClientSide()) {
            NeoForge.EVENT_BUS.register(ModCommands.clientRegister);
            bus.register(ModKeyMappings.registryKeyMapping);
            ModClientTickEvents.INSTANCE.registry(NeoForge.EVENT_BUS);
            ModScreenEventKeyPressed.INSTANCE.registry(NeoForge.EVENT_BUS);
        }
    }
}
*///? }