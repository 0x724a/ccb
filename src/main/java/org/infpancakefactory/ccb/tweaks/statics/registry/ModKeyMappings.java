package org.infpancakefactory.ccb.tweaks.statics.registry;

import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import org.infpancakefactory.ccb.tweaks.Platform;
import org.infpancakefactory.ccb.tweaks.cross.registry.keymapping.RegistryKeyMapping;
import org.infpancakefactory.ccb.tweaks.statics.field.ModFieldRLAndTranslateKey;
import org.lwjgl.glfw.GLFW;

public class ModKeyMappings {
    public static RegistryKeyMapping registryKeyMapping;
    public static KeyMapping KEYMAPPING_RELEASE_MOUSE_KEY;
    public static KeyMapping KEYMAPPING_OPEN_SQUAREFUL_HELPER_SCREEN;
    static {
        if (Platform.INSTANCE.isClientSide()) {
            registryKeyMapping = new RegistryKeyMapping();
            KEYMAPPING_RELEASE_MOUSE_KEY = registryKeyMapping.add(new KeyMapping(
                    ModFieldRLAndTranslateKey.HUD_ACTIONS,
                    InputConstants.Type.KEYSYM,
                    GLFW.GLFW_KEY_LEFT_ALT,
                    ModKeyCategorys.CATEGORY_CCBTWEAKS.get()
            ));
            KEYMAPPING_OPEN_SQUAREFUL_HELPER_SCREEN = registryKeyMapping.add(new KeyMapping(
                    ModFieldRLAndTranslateKey.SQUAREFUL_HELPER_OPEN,
                    InputConstants.Type.KEYSYM,
                    GLFW.GLFW_KEY_F10,
                    ModKeyCategorys.CATEGORY_CCBTWEAKS.get()
            ));
        }
    }
}
