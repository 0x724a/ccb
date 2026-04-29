package org.infpancakefactory.ccb.tweaks.statics.event;

import org.infpancakefactory.ccb.tweaks.cross.registry.event.tick.RegistryClientTickEvent;
import org.infpancakefactory.ccb.tweaks.dyn.client.hudactions.ReleaseMouse;

public class ModClientTickEvents {
    public static RegistryClientTickEvent INSTANCE = new RegistryClientTickEvent();
    static {
        INSTANCE.addPost(x -> {
            ReleaseMouse.releaseMouseLogic();
        });
    }
}
