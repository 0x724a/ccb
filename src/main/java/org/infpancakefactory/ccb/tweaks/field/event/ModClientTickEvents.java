package org.infpancakefactory.ccb.tweaks.field.event;

import org.infpancakefactory.ccb.tweaks.auto.registry.event.tick.RegistryClientTickEvent;
import org.infpancakefactory.ccb.tweaks.client.feature.hudactions.ReleaseMouse;
import org.infpancakefactory.ccb.tweaks.client.feature.squareful.helper.SquarefulHelperScreenOpen;

public class ModClientTickEvents {
    public static RegistryClientTickEvent INSTANCE = new RegistryClientTickEvent();
    static {
        INSTANCE.addPost(x -> {
            ReleaseMouse.releaseMouseLogic();
        });
    }
}
