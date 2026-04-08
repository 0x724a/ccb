package org.infpancakefactory.ccb.tweaks.field.registry;

//? neoforge {
/*import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.common.NeoForge;
import org.infpancakefactory.ccb.tweaks.Platform;
import org.infpancakefactory.ccb.tweaks.field.command.ModCommands;
import org.infpancakefactory.ccb.tweaks.field.event.*;
import org.infpancakefactory.ccb.tweaks.field.keymapping.ModKeyMappings;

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