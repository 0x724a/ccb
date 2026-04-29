package org.infpancakefactory.ccb.tweaks.dyn.client.hudactions;

import net.minecraft.client.Minecraft;
import org.infpancakefactory.ccb.tweaks.statics.config.ClientConfig;
import org.infpancakefactory.ccb.tweaks.statics.registry.ModKeyMappings;

public class ReleaseMouse {
    static boolean releaseStatus = false;
    static boolean mouseDown = false;

    public static void releaseMouseLogic() {
        if (!ClientConfig.RELEASE_MOUSE_ENABLED.get() || Minecraft.getInstance().screen != null ) return;
        var mouse = Minecraft.getInstance().mouseHandler;
        mouseDown = ModKeyMappings.KEYMAPPING_RELEASE_MOUSE_KEY.isDown();
        if (mouse.isMouseGrabbed() && mouseDown) {
            mouse.releaseMouse();
            releaseStatus = true;
        } else if (releaseStatus && !mouseDown) {
            mouse.grabMouse();
            releaseStatus = false;
        }
    }
}