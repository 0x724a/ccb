package org.infpancakefactory.ccb.tweaks.client;

//? if neoforge {
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
import net.neoforged.neoforge.common.util.Lazy;
//? } else if fabric {
/*import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.impl.client.keybinding.KeyBindingRegistryImpl;
*///? }
import com.mojang.blaze3d.platform.InputConstants;
import net.minecraft.client.KeyMapping;
import net.minecraft.client.Minecraft;
//? legacyforge {
/*import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
import net.minecraftforge.common.util.Lazy;
import net.minecraftforge.event.TickEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
*///? }
//? >=1.21.11
//import net.minecraft.resources.Identifier;
import org.infpancakefactory.ccb.api.general.resource.resourcelocation.CCBAPIResourceLocation;
import org.infpancakefactory.ccb.tweaks.CommonEntrypoint;
import org.infpancakefactory.ccb.tweaks.config.ClientConfig;
import org.infpancakefactory.ccb.tweaks.constant.languagekey.ModLanguageKey;
import org.infpancakefactory.ccb.tweaks.constant.resourcelocation.ModResourceLocation;
import org.lwjgl.glfw.GLFW;
//? neoforge
@EventBusSubscriber(value = Dist.CLIENT)
//? legacyforge
//@Mod.EventBusSubscriber(value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class PressButtonEvent {
    //? neoforge || legacyforge {
    public static final Lazy<KeyMapping> KEYMAPPING_RELEASE_MOUSE = Lazy.of(() ->
            new KeyMapping(ModLanguageKey.RELEASE_MOUSE, InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_LEFT_ALT,
            //? < 1.21.11
            KeyMapping.CATEGORY_INTERFACE
            //? >= 1.21.11
            //new KeyMapping.Category((Identifier) ModResourceLocation.RELEASE_MOUSE)
    ));
    //? } else fabric {
    /*public static final KeyMapping KEYMAPPING_RELEASE_MOUSE = new KeyMapping(ModLanguageKey.RELEASE_MOUSE, InputConstants.Type.KEYSYM, GLFW.GLFW_KEY_LEFT_ALT,
            //? < 1.21.11
            //KeyMapping.CATEGORY_INTERFACE
            //? >= 1.21.11
            new KeyMapping.Category(CCBAPIResourceLocation.fromNamespaceAndPath(CommonEntrypoint.MOD_ID, "releasemouse"))
    );*/
    //? }
    //? if neoforge || legacyforge {
    @SubscribeEvent // on the mod event bus only on the physical client
    public static void registerBindings(RegisterKeyMappingsEvent event) {
        //? >=1.21.11
        //KeyMapping.Category.register((Identifier) ModResourceLocation.RELEASE_MOUSE);
        event.register(KEYMAPPING_RELEASE_MOUSE.get());
    }
    //? }
    static boolean releaseStatus = false;
    static boolean mouseDown = false;

    //? if neoforge || legacyforge {
    @SubscribeEvent
    //? legacyforge
    //public static void releaseMouseEventRegistry (TickEvent.ClientTickEvent event) {
    //? neoforge
    public static void releaseMouseEventRegistry (ClientTickEvent.Post event) {
        releaseMouseLogic();
    }
    //? } else fabric {
    /*public static void releaseMouseEventRegistry() {
        //? <1.21.11
        //KeyBindingRegistryImpl.addCategory("ccb.tweaks.releasemouse");
        //? >= 1.21.11
        KeyMapping.Category.register((Identifier) ModResourceLocation.RELEASE_MOUSE);
        KeyBindingRegistryImpl.registerKeyBinding(KEYMAPPING_RELEASE_MOUSE);
        ClientTickEvents.START_CLIENT_TICK.register(client -> {
            releaseMouseLogic();
        });
    }
    *///? }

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