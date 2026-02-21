package org.infpancakefactory.ccb.tweaks.client.feature.hudactions;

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
import org.infpancakefactory.ccb.tweaks.config.ClientConfig;
import org.infpancakefactory.ccb.tweaks.field.languagekey.ModLanguageKey;
import org.lwjgl.glfw.GLFW;
//? neoforge
@EventBusSubscriber(value = Dist.CLIENT)
//? legacyforge
//@Mod.EventBusSubscriber(value = Dist.CLIENT, bus = Mod.EventBusSubscriber.Bus.FORGE)
public class ReleaseMouseEvent {

    //? legacyforge || neoforge {
    @SubscribeEvent
    public static void registerBindings(RegisterKeyMappingsEvent event) {
        //? >=1.21.11
        //KeyMapping.Category.register(ReleaseMouse.RELEASE_MOUSE_RL);
        event.register(ReleaseMouse.KEYMAPPING_RELEASE_MOUSE.get());
    }

    @SubscribeEvent//? }
    public static void releaseMouseEventRegistry (//? legacyforge
            //TickEvent.ClientTickEvent event
            //? neoforge
            ClientTickEvent.Post event
    ) {
        //? fabric {
        /*//? <1.21.11
        KeyBindingRegistryImpl.addCategory(ReleaseMouse.CATEGORY);
        /^//? >= 1.21.11
        //KeyMapping.Category.register(ReleaseMouse.RELEASE_MOUSE_RL);
        KeyBindingRegistryImpl.registerKeyBinding(ReleaseMouse.KEYMAPPING_RELEASE_MOUSE);
        ClientTickEvents.START_CLIENT_TICK.register(client -> {
            ReleaseMouse.releaseMouseLogic();
        });^/
        *///? } else
        ReleaseMouse.releaseMouseLogic();
    }
}