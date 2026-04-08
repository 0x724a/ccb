package org.infpancakefactory.ccb.tweaks.client.gui.simple.widget;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.network.chat.Component;

public class CustomEditBox extends EditBox {
    public CustomEditBox(Font font, int x, int y, int width, int height, Component message) {
        super(font, x, y, width, height, null, message);
    }

    public CustomEditBox(Font font, Component message) {
        super(font, 0, 0, 0, 0, null, message);
    }

    public static CustomEditBox of(Font font, Component message) {
        return new CustomEditBox(font, message);
    }

    public void setXYWH(int x, int y, int width, int height) {
        this.setX(x);
        //? >=1.20
        //this.setY(y);
        //? <1.20
        this.y = y;
        this.setWidth(width);
        //? >=1.20
        //this.setHeight(height);
        //? <1.20
        this.height = height;
    }


    @Override//? >=1.20
    //public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
    //? <1.20
    public void render(PoseStack guiGraphics, int mouseX, int mouseY, float partialTick) {
        //? >=1.20
        //super.renderWidget(guiGraphics, mouseX, mouseY, partialTick);
        //? <1.20
        super.render(guiGraphics, mouseX, mouseY, partialTick);
    }
}
