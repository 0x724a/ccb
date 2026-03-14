package org.infpancakefactory.ccb.tweaks.client.gui.config;

import net.minecraft.client.Minecraft;
import net.minecraft.network.chat.Component;
import org.infpancakefactory.ccb.tweaks.client.gui.simple.SimpleScreen;

public class ConfigScreenCreator {
    public static SimpleScreen open() {
        return new SimpleScreen(
                Component.nullToEmpty("Config Screen"),
                Minecraft.getInstance().screen
        );
    }
}
