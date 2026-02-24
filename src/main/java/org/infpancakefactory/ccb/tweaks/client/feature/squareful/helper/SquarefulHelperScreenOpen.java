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
import net.minecraft.client.gui.screens.Screen;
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
