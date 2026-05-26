package org.infpancakefactory.ccb.tweaks.statics.event;

import org.infpancakefactory.ccb.tweaks.Platform;
import org.infpancakefactory.ccb.tweaks.cross.registry.event.tick.RegistryClientTickEvent;
import org.infpancakefactory.ccb.tweaks.dyn.client.hudactions.ReleaseMouse;

public class ModClientTickEvents {
    public static RegistryClientTickEvent INSTANCE;
    static {
        if (Platform.INSTANCE.isClientSide()) {
            INSTANCE = new RegistryClientTickEvent();
            INSTANCE.addPost(x -> {
                ReleaseMouse.releaseMouseLogic();
            });
        }
    }
}
