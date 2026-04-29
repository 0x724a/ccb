package org.infpancakefactory.ccb.tweaks.dyn.client.squarefulhelper;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.Minecraft;
import org.infpancakefactory.ccb.tweaks.Platform;
import org.infpancakefactory.ccb.tweaks.cross.united.minecraft.Tell;
import org.infpancakefactory.ccb.tweaks.dyn.client.gui.feature.squarefulhelper.SquarefulHelperScreen;

public class SquarefulHelperScreenOpen {
    public static void openScreen(boolean keyDown, Screen screen) {
        if (keyDown && !(screen instanceof SquarefulHelperScreen)) {
            Tell.te( () -> Minecraft.getInstance().setScreen(new SquarefulHelperScreen(screen)));
        }
    }
}
