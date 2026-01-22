package org.infpancakefactory.ccb.tweaks.feature.squareful.helper;

import com.mojang.blaze3d.platform.InputConstants;
//? fabric {
/*import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents;
import net.fabricmc.fabric.impl.client.keybinding.KeyBindingRegistryImpl;
*///? }


import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
//? neoforge {
//? >= 1.21.11
//import net.minecraft.client.input.KeyEvent;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.client.event.ScreenEvent;
import net.neoforged.neoforge.common.util.Lazy;
//? } else legacyforge {
/*import net.minecraftforge.api.distmarker.Dist;
import icyllis.modernui.mc.forge.ModernUIForge;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.client.event.ScreenEvent;
import net.minecraftforge.common.util.Lazy;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
*///? }
import org.infpancakefactory.ccb.tweaks.api.Platform;
import org.infpancakefactory.ccb.tweaks.config.ClientConfig;
import org.lwjgl.glfw.GLFW;
//? neoforge
@EventBusSubscriber(value = Dist.CLIENT)
//? legacyforge
//@Mod.EventBusSubscriber(value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class SquarefulHelperScreenOpen {
    //? neoforge || legacyforge {
    public static final Lazy<KeyMapping> KEYMAPPING_OPEN_SQUAREFUL_HELPER_SCREEN = Lazy.of(() -> new KeyMapping("ccb.tweaks.screen.squarefulhelper.open", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_F10,
            //? < 1.21.11
            KeyMapping.CATEGORY_INTERFACE
            //? >= 1.21.11
            //KeyMapping.Category.GAMEPLAY
    ));
    //? } else fabric
    //public static final KeyMapping KEYMAPPING_OPEN_SQUAREFUL_HELPER_SCREEN = new KeyMapping("ccb.tweaks.screen.squarefulhelper.open", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_F10, KeyMapping.CATEGORY_INTERFACE);

    //? if neoforge || legacyforge {
    @SubscribeEvent()
    public static void registerBindings(RegisterKeyMappingsEvent event) {
        event.register(KEYMAPPING_OPEN_SQUAREFUL_HELPER_SCREEN.get());
    }
    //? }

    //? if neoforge || legacyforge {
    @SubscribeEvent
    //? neoforge
    public static void actionRegistry (ScreenEvent.KeyPressed.Post event) {
    //? legacyforge
    //public static void actionRegistry (ScreenEvent.KeyPressed event) {
        if (!ClientConfig.ALLOW_SQUAREFUL_HELPER_USES.get()) return;
        generalAction(Minecraft.getInstance());
        var keyDown = KEYMAPPING_OPEN_SQUAREFUL_HELPER_SCREEN
                            //? neoforge || legacyforge
                            .get()
                            //? < 1.21.11
                            .matches(event.getKeyCode(), event.getScanCode());
                            //? >= 1.21.11
                            //.matches(new KeyEvent(event.getKeyCode(), event.getScanCode(), event.getModifiers()));
                    if (keyDown && !(Minecraft.getInstance().screen instanceof SquarefulHelperScreen)) {
                        //? < 1.21.3
                        Minecraft.getInstance().tell(() -> {
                        //? >= 1.21.3
                        //Minecraft.getInstance().schedule(() -> {
                            if (Platform.INSTANCE.isModLoaded("modernui")) {
                                //? !(1.21.5 || 1.21.11 || 26.1)
                                SquarefulHelperScreenMUI.open();
                            } else {
                                Minecraft.getInstance().setScreen(
                                        new SquarefulHelperScreen(Minecraft.getInstance().screen)
                                );
                            }
                        });
                    }
    }
    //? } else fabric {
    /*public static void actionRegistry() {
        KeyBindingRegistryImpl.addCategory("ccb.tweaks.screen.squarefulhelper");
        KeyBindingRegistryImpl.registerKeyBinding(KEYMAPPING_OPEN_SQUAREFUL_HELPER_SCREEN);
        ClientTickEvents.START_CLIENT_TICK.register(client -> {
            if (!ClientConfig.ALLOW_SQUAREFUL_HELPER_USES.get()) return;
            if (client != null) {
                generalAction(client);
                if (client.screen != null) {
                    ScreenKeyboardEvents.afterKeyPress(client.screen).register((screen, i, i1, i2) -> {
                        var keyDown = KEYMAPPING_OPEN_SQUAREFUL_HELPER_SCREEN
                                .matches(i, i1);
                        if (keyDown && !(Minecraft.getInstance().screen instanceof SquarefulHelperScreen)) {
                            if (Platform.INSTANCE.isModLoaded("modernui")) {
                                //? !1.21.5
                                SquarefulHelperScreenMUI.open();
                            } else {
                                //? <1.21.2
                                Minecraft.getInstance().tell(() -> {
                                //? >=1.21.2
                                //Minecraft.getInstance().schedule(() -> {
                                    Minecraft.getInstance().setScreen(
                                            new SquarefulHelperScreen(Minecraft.getInstance().screen)
                                    );
                                });
                            }
                        }
                    });
                }
            }
        });

    }
    *///? }
    public static void generalAction(Minecraft client) {
        var keyDown = KEYMAPPING_OPEN_SQUAREFUL_HELPER_SCREEN
                //? neoforge || legacyforge
                .get()
                .isDown();
        if (keyDown) {
            //? < 1.21.3
            Minecraft.getInstance().tell(() -> {
            //? >= 1.21.3
            //Minecraft.getInstance().schedule(() -> {
                //? !(1.21.5 || 1.21.11 || 26.1) {
                if (Platform.INSTANCE.isModLoaded("modernui")) {
                    SquarefulHelperScreenMUI.open();
                } else {
                //? }
                    Minecraft.getInstance().setScreen (
                            new SquarefulHelperScreen(Minecraft.getInstance().screen)
                    );
                //? !(1.21.5 || 1.21.11 || 26.1)
                }
            });
        }
    }

}
