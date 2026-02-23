package org.infpancakefactory.ccb.tweaks.client.feature.hudactions;

//? neoforge
import net.neoforged.neoforge.common.util.Lazy;
//? legacyforge
//import net.minecraftforge.common.util.Lazy;
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
//? >=1.21.11
//import net.minecraft.resources.Identifier;
import org.infpancakefactory.ccb.tweaks.CommonEntrypoint;
import org.infpancakefactory.ccb.tweaks.config.ClientConfig;
import org.infpancakefactory.ccb.tweaks.field.keymapping.ModKeyMappings;
import org.infpancakefactory.ccb.tweaks.field.languagekey.ModLanguageKey;
import org.lwjgl.glfw.GLFW;
import org.infpancakefactory.ccb.tweaks.compat.minecraft.ResourceLocationParse;
import org.infpancakefactory.ccb.tweaks.field.resourcelocation.ModResourceLocation;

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