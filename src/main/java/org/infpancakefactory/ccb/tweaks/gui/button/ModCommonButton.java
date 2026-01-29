package org.infpancakefactory.ccb.tweaks.gui.button;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.network.chat.*;

//? < 1.21.9
public class ModCommonButton extends Button {
//? >=1.21.9
//public class ModCommonButton extends Button.Plain {
    //? >=1.20 {
    public ModCommonButton(int x, int y, int width, int height, Component message, Button.OnPress onPress, Button.CreateNarration createNarration) {
        super(x, y, width, height, message, onPress, createNarration);
    }//? } elif < 1.20 {
    /*public ModCommonButton(int x, int y, int width, int height, Component message, OnPress onPress) {
        super(x, y, width, height, message, onPress);
    }*///? }
    public static Button buildFromInit(
            int x, int y, int width, int height,
            Component message, Button.OnPress onPress
            //? >= 1.20
            , Button.CreateNarration createNarration
    ) {
        return new ModCommonButton(
                x, y, width, height, message, onPress
                //? >= 1.20
                , createNarration
        );
    }
    public static Button buildFromInit(
            int x, int y, int width, int height,
            Component message, Button.OnPress onPress
    ) {
        return new ModCommonButton(
                x, y, width, height, message, onPress
                //? >= 1.20
                , a -> Component.literal(message.toString())
        );
    }
}
