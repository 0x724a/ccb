package org.infpancakefactory.ccb.tweaks.client.feature.squareful.helper;

import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.Minecraft;
import org.infpancakefactory.ccb.tweaks.Platform;
import org.infpancakefactory.ccb.tweaks.compat.minecraft.Tell;
import org.infpancakefactory.ccb.tweaks.client.gui.feature.squarefulhelper.SquarefulHelperScreen;
import org.infpancakefactory.ccb.tweaks.client.gui.feature.squarefulhelper.SquarefulHelperScreenMUI;

public class SquarefulHelperScreenOpen {
    public static void openScreen(boolean keyDown, Screen screen) {
        if (keyDown && !(screen instanceof SquarefulHelperScreen)) {
            Tell.tell(Minecraft.getInstance(), () -> {
                if (Platform.INSTANCE.isModLoaded("modernui"))
                    SquarefulHelperScreenMUI.open(screen);
                else
                    Minecraft.getInstance().setScreen(new SquarefulHelperScreen(screen));
            });
        }
    }
}
