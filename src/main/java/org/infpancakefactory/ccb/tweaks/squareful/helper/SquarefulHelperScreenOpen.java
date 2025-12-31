package org.infpancakefactory.ccb.tweaks.squareful.helper;

import com.mojang.blaze3d.platform.InputConstants;
//? fabric {
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.impl.client.keybinding.KeyBindingRegistryImpl;
//? }
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
//? neoforge {
/*import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.common.util.Lazy;
*///? }

import org.infpancakefactory.ccb.tweaks.config.ClientConfig;
import org.lwjgl.glfw.GLFW;
//? neoforge
//@EventBusSubscriber
public class SquarefulHelperScreenOpen {
    //? neoforge {
    /*public static final Lazy<KeyMapping> KEYMAPPING_OPEN_SQUAREFUL_HELPER_SCREEN = Lazy.of(() -> new KeyMapping("ccb.tweaks.screen.squarefulhelper.open", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_F10, KeyMapping.CATEGORY_INTERFACE));
    *///? } else fabric
    public static final KeyMapping KEYMAPPING_OPEN_SQUAREFUL_HELPER_SCREEN = new KeyMapping("ccb.tweaks.screen.squarefulhelper.open", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_F10, KeyMapping.CATEGORY_INTERFACE);

    //? if neoforge {
    /*@SubscribeEvent // on the mod event bus only on the physical client
    public static void registerBindings(RegisterKeyMappingsEvent event) {
        event.register(KEYMAPPING_OPEN_SQUAREFUL_HELPER_SCREEN.get());
    }
    *///? }

    //? if neoforge {
    /*@SubscribeEvent
    public static void actionRegistry (ClientTickEvent.Post event) {
        generalAction();
    }
    *///? } else fabric {
    public static void actionRegistry() {
        KeyBindingRegistryImpl.addCategory("ccb.tweaks.screen.squarefulhelper");
        KeyBindingRegistryImpl.registerKeyBinding(KEYMAPPING_OPEN_SQUAREFUL_HELPER_SCREEN);
        ClientTickEvents.START_CLIENT_TICK.register(client -> {
            generalAction();
        });
    }
    //? }
    public static void generalAction() {
        if (!ClientConfig.ALLOW_SQUAREFUL_HELPER_USES.get()) return;
        var keyDown = KEYMAPPING_OPEN_SQUAREFUL_HELPER_SCREEN
                //? neoforge
                //.get()
                .isDown();
        if (keyDown) {
            Minecraft.getInstance().tell(() -> {
                Minecraft.getInstance().setScreen (
                        new SquarefulHelperScreen(Minecraft.getInstance().screen)
                );
            });
        }
    }

}
