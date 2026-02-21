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
import org.infpancakefactory.ccb.tweaks.field.languagekey.ModLanguageKey;
import org.lwjgl.glfw.GLFW;
import org.infpancakefactory.ccb.tweaks.compat.minecraft.ResourceLocationParse;
import org.infpancakefactory.ccb.tweaks.field.resourcelocation.ModResourceLocation;

public class ReleaseMouse {
    static boolean releaseStatus = false;
    static boolean mouseDown = false;

    //? >= 1.21.11 {
    /*public static KeyMapping.Category CATEGORY = new KeyMapping.Category(ResourceLocationParse.fromNamespaceAndPath(CommonEntrypoint.MOD_ID, "releasemouse"));
    public static Identifier RELEASE_MOUSE_RL = (Identifier) ModResourceLocation.RELEASE_MOUSE;
    *///? } else
    public static String CATEGORY = ModLanguageKey.CCB_TWEAKS;


    public static final KeyMapping KEYMAPPING_RELEASE_MOUSE_KEY = new KeyMapping(
            ModLanguageKey.RELEASE_MOUSE,
            InputConstants.Type.KEYSYM,
            GLFW.GLFW_KEY_LEFT_ALT,
            CATEGORY
    );

    //? neoforge || legacyforge
    public static final Lazy<KeyMapping> KEYMAPPING_RELEASE_MOUSE = Lazy.of(() -> KEYMAPPING_RELEASE_MOUSE_KEY);
    //? fabric
    //public static final KeyMapping KEYMAPPING_RELEASE_MOUSE = KEYMAPPING_RELEASE_MOUSE_KEY;

    public static void releaseMouseLogic() {
        if (!ClientConfig.RELEASE_MOUSE_ENABLED.get()) return;
        var mouse = Minecraft.getInstance().mouseHandler;
        mouseDown = KEYMAPPING_RELEASE_MOUSE
                //? neoforge || legacyforge
                .get()
                .isDown();

        if (mouse.isMouseGrabbed() && mouseDown) {
            mouse.releaseMouse();
            releaseStatus = true;
        } else if (releaseStatus && !mouseDown) {
            mouse.grabMouse();
            releaseStatus = false;
        }
    }
}