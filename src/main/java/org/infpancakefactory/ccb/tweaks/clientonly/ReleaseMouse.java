package org.infpancakefactory.ccb.tweaks.clientonly;

//? if neoforge {
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.InputEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.common.util.Lazy;
//? } else if fabric {
/*import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.impl.client.keybinding.KeyBindingRegistryImpl;
*///? }
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;

import org.infpancakefactory.ccb.tweaks.config.AutoSettingConfig;
import org.infpancakefactory.ccb.tweaks.config.ClientConfig;
import org.infpancakefactory.ccb.tweaks.config.Config;
import org.lwjgl.glfw.GLFW;
//? if neoforge {
@EventBusSubscriber(value = Dist.CLIENT)
public class ReleaseMouse {
    public static final Lazy<KeyMapping> KEYMAPPING_RELEASE_MOUSE = Lazy.of(() -> new KeyMapping("ccb.tweaks.releasemouse", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_LEFT_ALT, KeyMapping.CATEGORY_INTERFACE));

    @SubscribeEvent // on the mod event bus only on the physical client
    public static void registerBindings(RegisterKeyMappingsEvent event) {
        event.register(KEYMAPPING_RELEASE_MOUSE.get());
    }
    static boolean releaseStatus = false;
    static boolean mouseDown = false;
    @SubscribeEvent
    public static void a (ClientTickEvent.Post event) {
        if (!ClientConfig.RELEASE_MOUSE_ENABLED.get()) return;
        mouseDown = KEYMAPPING_RELEASE_MOUSE.get().isDown();
        if (mouseDown && Minecraft.getInstance().mouseHandler.isMouseGrabbed()) {
            Minecraft.getInstance().mouseHandler.releaseMouse();
            releaseStatus = true;
        } else if (releaseStatus && !mouseDown) {
            Minecraft.getInstance().mouseHandler.grabMouse();
            releaseStatus = false;
        }
    }
}
//? } else if fabric {
/*public class ReleaseMouse {
    public static final KeyMapping KEYMAPPING_RELEASE_MOUSE = new KeyMapping("ccb.tweaks.releasemouse", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_LEFT_ALT, KeyMapping.CATEGORY_INTERFACE);
    static boolean releaseStatus = false;
    static boolean mouseDown = false;
    public static void releaseMouseEventReg() {
        KeyBindingRegistryImpl.addCategory("ccb.tweaks.releasemouse");
        KeyBindingRegistryImpl.registerKeyBinding(KEYMAPPING_RELEASE_MOUSE);
        ClientTickEvents.START_CLIENT_TICK.register(client -> {
            if (!ClientConfig.RELEASE_MOUSE_ENABLED.get()) return;
            mouseDown = KEYMAPPING_RELEASE_MOUSE.isDown();
            if (mouseDown && Minecraft.getInstance().mouseHandler.isMouseGrabbed()) {
                Minecraft.getInstance().mouseHandler.releaseMouse();
                releaseStatus = true;
            } else if (releaseStatus && !mouseDown) {
                Minecraft.getInstance().mouseHandler.grabMouse();
                releaseStatus = false;
            }
        });
    }


}
*///? }