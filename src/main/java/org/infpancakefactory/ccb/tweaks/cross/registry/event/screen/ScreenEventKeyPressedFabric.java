package org.infpancakefactory.ccb.tweaks.cross.registry.event.screen;

import net.minecraft.client.KeyMapping;
import net.minecraft.client.gui.screens.Screen;

public interface ScreenEventKeyPressedFabric {
    void action(Screen screen, int keyCode, int scanCode, int actionCode);
}
