package org.infpancakefactory.ccb.tweaks.statics.event;

import org.infpancakefactory.ccb.tweaks.cross.registry.event.screen.RegistryScreenEventKeyPressed;
import org.infpancakefactory.ccb.tweaks.dyn.client.squarefulhelper.SquarefulHelperScreenOpen;
import org.infpancakefactory.ccb.tweaks.cross.united.minecraft.MatchesKeyEvent;
import org.infpancakefactory.ccb.tweaks.statics.registry.ModKeyMappings;

public class ModScreenEventKeyPressed {
    public static RegistryScreenEventKeyPressed INSTANCE = new RegistryScreenEventKeyPressed();
    static {
        INSTANCE.addPost((
                x,
                keysym
                , scancode, i3
        ) -> {
            var keyDown = MatchesKeyEvent.matches(
                    ModKeyMappings.KEYMAPPING_OPEN_SQUAREFUL_HELPER_SCREEN,
                    keysym,
                    scancode,
                    i3
            );
            SquarefulHelperScreenOpen.openScreen(keyDown, x);
        });
    }
}
