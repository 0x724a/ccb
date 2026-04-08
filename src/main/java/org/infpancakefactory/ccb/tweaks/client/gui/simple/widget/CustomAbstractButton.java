package org.infpancakefactory.ccb.tweaks.client.gui.simple.widget;

import com.mojang.blaze3d.vertex.PoseStack;
//? >=1.20
//import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import org.infpancakefactory.ccb.tweaks.compat.minecraft.GuiGraphicsIn;

public abstract class CustomAbstractButton extends AbstractButton {

    public CustomAbstractButton(int x, int y, int width, int height, Component message) {
        super(x, y, width, height, message);
    }

    @Override//? >=1.20
    //protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
    //? <1.20
    public void render(PoseStack guiGraphics, int mouseX, int mouseY, float partialTick) {
        ccbtweaks$renderWidget(GuiGraphicsIn.of(guiGraphics), mouseX, mouseY, partialTick);
    }
    public void ccbtweaks$renderWidget(GuiGraphicsIn guiGraphics, int mouseX, int mouseY, float partialTick) {
        //? >=1.20
        //super.renderWidget(guiGraphics.getGraphics(), mouseX, mouseY, partialTick);
        //? <1.20
        super.render(guiGraphics.getGraphics(), mouseX, mouseY, partialTick);
    }
}
