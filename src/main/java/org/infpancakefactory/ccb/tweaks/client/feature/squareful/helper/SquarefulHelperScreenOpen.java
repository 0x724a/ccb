package org.infpancakefactory.ccb.tweaks.client.feature.squareful.helper;

import com.mojang.blaze3d.platform.InputConstants;
//? fabric {
/*import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.screen.v1.ScreenKeyboardEvents;
import net.fabricmc.fabric.impl.client.keybinding.KeyBindingRegistryImpl;
*///? }

//? >= 1.21.11 {
/*import net.minecraft.client.input.KeyEvent;
import net.minecraft.resources.Identifier;
*///? }
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
//? neoforge {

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
import org.infpancakefactory.ccb.tweaks.CommonEntrypoint;
import org.infpancakefactory.ccb.tweaks.Platform;
import org.infpancakefactory.ccb.tweaks.compat.minecraft.ResourceLocationParse;
import org.infpancakefactory.ccb.tweaks.compat.minecraft.Tell;
import org.infpancakefactory.ccb.tweaks.config.ClientConfig;
import org.infpancakefactory.ccb.tweaks.client.gui.feature.squarefulhelper.SquarefulHelperScreen;
import org.infpancakefactory.ccb.tweaks.client.gui.feature.squarefulhelper.SquarefulHelperScreenMUI;
import org.infpancakefactory.ccb.tweaks.field.keymapping.ModKeyMappings;
import org.infpancakefactory.ccb.tweaks.field.resourcelocation.ModResourceLocation;
import org.lwjgl.glfw.GLFW;

public class SquarefulHelperScreenOpen {

    //? neoforge
    public static void actionRegistry (ScreenEvent.KeyPressed.Post event) {
    //? legacyforge
    //public static void actionRegistry (ScreenEvent.KeyPressed event) {

        //? neoforge || legacyforge {
        if (!ClientConfig.ALLOW_SQUAREFUL_HELPER_USES.get()) return;
        var keyDown = ModKeyMappings.KEYMAPPING_OPEN_SQUAREFUL_HELPER_SCREEN
                //? < 1.21.11
                .matches(event.getKeyCode(), event.getScanCode());
        //? >= 1.21.11
        //.matches(new KeyEvent(event.getKeyCode(), event.getScanCode(), event.getModifiers()));
        openScreen(keyDown);
    }
    //? }

    //? fabric {
    /*public static void actionRegistry() {
        ClientTickEvents.START_CLIENT_TICK.register(client -> {
            if (!ClientConfig.ALLOW_SQUAREFUL_HELPER_USES.get()) return;
            if (client.screen != null) {
                ScreenKeyboardEvents.afterKeyPress(client.screen).register((//? < 1.21.11
                        screen, i, i1, i2
                        //? >= 1.21.11
                        //screen, i
                ) -> {
                    var keyDown = ModKeyMappings.KEYMAPPING_OPEN_SQUAREFUL_HELPER_SCREEN
                            .matches(
                                    i//? <1.21.11
                                    , i1
                            );
                    openScreen(keyDown);
                });
            }
        });

    }*///? }
    public static void openScreen(boolean keyDown) {
        var mc = Minecraft.getInstance();
        if (keyDown && !(mc.screen instanceof SquarefulHelperScreen)) {
            Tell.tell(mc, () -> {
                if (Platform.INSTANCE.isModLoaded("modernui"))
                    SquarefulHelperScreenMUI.open();
                else
                    mc.setScreen(new SquarefulHelperScreen(Minecraft.getInstance().screen));
            });
        }
    }
}
