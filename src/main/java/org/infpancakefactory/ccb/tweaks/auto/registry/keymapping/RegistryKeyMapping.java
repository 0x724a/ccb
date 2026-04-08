package org.infpancakefactory.ccb.tweaks.auto.registry.keymapping;

import net.minecraft.client.KeyMapping;
//? neoforge {
/*import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.neoforge.client.event.RegisterKeyMappingsEvent;
*///? }

//? fabric {
import net.fabricmc.fabric.impl.client.keybinding.KeyBindingRegistryImpl;
//? }
//? legacyforge {
/*import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.client.event.RegisterKeyMappingsEvent;
*///? }

import java.util.ArrayList;
import java.util.List;

public class RegistryKeyMapping {
    List<KeyMapping> keyMappings = new ArrayList<>();

    public RegistryKeyMapping() {}

    public KeyMapping add(KeyMapping keyMapping) {
        keyMappings.add(keyMapping);
        return keyMapping;
    }

    //? legacyforge || neoforge {
    /*@SubscribeEvent
    public void registry(RegisterKeyMappingsEvent event) {
        for (KeyMapping keyMapping : keyMappings) {
            event.register(keyMapping);
        }
    }
    *///? }

    //? fabric {
    public void registry() {
        for (KeyMapping keyMapping : keyMappings) {
            KeyBindingRegistryImpl.registerKeyBinding(keyMapping);
        }
    }
    
    //? }
}
