package org.infpancakefactory.ccb.tweaks.field.event;

import org.infpancakefactory.ccb.tweaks.auto.registry.event.screen.RegistryScreenEventKeyPressed;
import org.infpancakefactory.ccb.tweaks.client.feature.squareful.helper.SquarefulHelperScreenOpen;
import org.infpancakefactory.ccb.tweaks.compat.minecraft.MatchesKeyEvent;
import org.infpancakefactory.ccb.tweaks.field.keymapping.ModKeyMappings;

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
