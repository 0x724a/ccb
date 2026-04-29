package org.infpancakefactory.ccb.tweaks.cross.united.minecraft;

import net.minecraft.client.KeyMapping;
//? >=1.21.11
//import net.minecraft.client.input.KeyEvent;

public class MatchesKeyEvent {
    public static boolean matches(KeyMapping keyMapping, int key, int scancode, int modifiers) {
        //? >=1.21.11
        //return keyMapping.matches(new KeyEvent(key, scancode, modifiers));
        //? <1.21.11
        return keyMapping.matches(key, scancode);
    }
}
