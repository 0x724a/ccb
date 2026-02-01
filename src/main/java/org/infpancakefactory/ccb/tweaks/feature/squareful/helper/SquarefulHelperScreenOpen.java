package org.infpancakefactory.ccb.tweaks.feature.squareful.helper;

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
import org.infpancakefactory.ccb.api.general.resource.resourcelocation.CCBAPIResourceLocation;
import org.infpancakefactory.ccb.tweaks.CommonEntrypoint;
import org.infpancakefactory.ccb.tweaks.api.Platform;
import org.infpancakefactory.ccb.tweaks.config.ClientConfig;
import org.infpancakefactory.ccb.tweaks.constant.resourcelocation.ModResourceLocation;
import org.infpancakefactory.ccb.tweaks.gui.feature.squarefulhelper.SquarefulHelperScreen;
//? >= 1.20.1 && !(1.21.11 || 26.1 || 1.21.5)
import org.infpancakefactory.ccb.tweaks.gui.feature.squarefulhelper.SquarefulHelperScreenMUI;
import org.lwjgl.glfw.GLFW;
//? neoforge
@EventBusSubscriber(value = Dist.CLIENT)
//? legacyforge
//@Mod.EventBusSubscriber(value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class SquarefulHelperScreenOpen {
    //? neoforge || legacyforge {
    public static final Lazy<KeyMapping> KEYMAPPING_OPEN_SQUAREFUL_HELPER_SCREEN = Lazy.of(() -> new KeyMapping("key.press.ccbtweaks.squarefulhelper.open", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_F10,
            //? < 1.21.11
            KeyMapping.CATEGORY_INTERFACE
            //? >= 1.21.11
            //new KeyMapping.Category((Identifier) ModResourceLocation.SQUAREFUL_HELPER)
    ));
    //? } else fabric {
    /*public static final KeyMapping KEYMAPPING_OPEN_SQUAREFUL_HELPER_SCREEN = new KeyMapping("key.press.ccbtweaks.squarefulhelper.open", InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_F10,
            //? <1.21.11
            //KeyMapping.CATEGORY_INTERFACE
            //? >=1.21.11
            new KeyMapping.Category((Identifier) ModResourceLocation.SQUAREFUL_HELPER)
    );
    *///? }
    //? if neoforge || legacyforge {
    @SubscribeEvent()
    public static void registerBindings(RegisterKeyMappingsEvent event) {
        //? >=1.21.11
        //KeyMapping.Category.register((Identifier) ModResourceLocation.SQUAREFUL_HELPER);
        event.register(KEYMAPPING_OPEN_SQUAREFUL_HELPER_SCREEN.get());
    }

    @SubscribeEvent
    //? neoforge
    public static void actionRegistry (ScreenEvent.KeyPressed.Post event) {
    //? legacyforge
    //public static void actionRegistry (ScreenEvent.KeyPressed event) {
        if (!ClientConfig.ALLOW_SQUAREFUL_HELPER_USES.get()) return;
        var keyDown = KEYMAPPING_OPEN_SQUAREFUL_HELPER_SCREEN //? neoforge || legacyforge
                            .get()
                            //? < 1.21.11
                            .matches(event.getKeyCode(), event.getScanCode());
                            //? >= 1.21.11
                            //.matches(new KeyEvent(event.getKeyCode(), event.getScanCode(), event.getModifiers()));
        openScreen(keyDown);
    }//? } else fabric {
    /*public static void actionRegistry() {//? <1.21.11
        //KeyBindingRegistryImpl.addCategory("ccb.tweaks.screen.squarefulhelper");
        //? >= 1.21.11
        KeyMapping.Category.register(CCBAPIResourceLocation.fromNamespaceAndPath(CommonEntrypoint.MOD_ID, "screen/squarefulhelper"));
        KeyBindingRegistryImpl.registerKeyBinding(KEYMAPPING_OPEN_SQUAREFUL_HELPER_SCREEN);
        ClientTickEvents.START_CLIENT_TICK.register(client -> {
            if (!ClientConfig.ALLOW_SQUAREFUL_HELPER_USES.get()) return;
            if (client.screen != null) {
                ScreenKeyboardEvents.afterKeyPress(client.screen).register((//? < 1.21.11
                        //screen, i, i1, i2
                        //? >= 1.21.11
                        screen, i
                ) -> {
                    var keyDown = KEYMAPPING_OPEN_SQUAREFUL_HELPER_SCREEN
                            .matches(
                                    i//? <1.21.11
                                    //, i1
                            );
                    openScreen(keyDown);
                });
            }
        });

    }*///? }
    public static void openScreen(boolean keyDown) {
        if (keyDown && !(Minecraft.getInstance().screen instanceof SquarefulHelperScreen)) {//? < 1.21.3
            Minecraft.getInstance().tell(() -> {
            //? >= 1.21.3
            //Minecraft.getInstance().schedule(() -> {
                if (Platform.INSTANCE.isModLoaded("modernui")) {//? !(1.21.5 || 1.21.11 || 26.1 || 1.18.2)
                    SquarefulHelperScreenMUI.open();
                } else {
                    Minecraft.getInstance().setScreen(
                            new SquarefulHelperScreen(Minecraft.getInstance().screen)
                    );
                }
            });
        }
    }
}
