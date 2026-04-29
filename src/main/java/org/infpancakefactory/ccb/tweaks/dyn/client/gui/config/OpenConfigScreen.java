package org.infpancakefactory.ccb.tweaks.dyn.client.gui.config;

import net.minecraft.client.Minecraft;

import java.util.Objects;

public class OpenConfigScreen {

    public static ConfigScreen open() {
        return new ConfigScreen(Minecraft.getInstance().screen);
    }
}
