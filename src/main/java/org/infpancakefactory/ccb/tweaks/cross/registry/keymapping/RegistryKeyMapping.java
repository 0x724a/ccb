package org.infpancakefactory.ccb.tweaks.cross.registry.keymapping;

import net.minecraft.client.KeyMapping;
//? neoforge {
/*import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
*///? }

//? fabric {
/*import net.fabricmc.fabric.impl.client.keybinding.KeyBindingRegistryImpl;
*///? }
//? legacyforge {

import net.minecraftforge.event.RegisterGameTestsEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
//? >=1.19
//import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
//? <1.19
import net.minecraftforge.client.ClientRegistry;
//? }

import java.util.ArrayList;
import java.util.List;

public class RegistryKeyMapping {
    List<KeyMapping> keyMappings = new ArrayList<>();

    public RegistryKeyMapping() {}

    public KeyMapping add(KeyMapping keyMapping) {
        keyMappings.add(keyMapping);
        return keyMapping;
    }

    //? (legacyforge && >=1.19) || neoforge {
    /*@SubscribeEvent
    public void registry(RegisterKeyMappingsEvent event) {
        for (KeyMapping keyMapping : keyMappings) {
            event.register(keyMapping);
        }
    }
    *///? } elif legacyforge && <1.19 {
    @SubscribeEvent
    public void registry(RegisterGameTestsEvent event) {
        for (KeyMapping keyMapping : keyMappings) {
            ClientRegistry.registerKeyBinding(keyMapping);
        }
    }
    //? }

    //? fabric {
    /*public void registry() {
        for (KeyMapping keyMapping : keyMappings) {
            KeyBindingRegistryImpl.registerKeyBinding(keyMapping);
        }
    }
    
    *///? }
}
