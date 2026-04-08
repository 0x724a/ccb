package org.infpancakefactory.ccb.tweaks.client.gui.simple;

import com.mojang.blaze3d.vertex.PoseStack;//? >=1.20
//import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.infpancakefactory.ccb.tweaks.compat.minecraft.GuiGraphicsIn;

public abstract class AbstractSimpleScreen extends Screen {
    protected AbstractSimpleScreen(Component title) {
        super(title);
    }

    @Override
    public void render(
            //? >=1.20
            //GuiGraphics pose
            //? <1.20
            PoseStack pose,
            int mouseX, int mouseY, float partialTick
    ) {
        ccbtweaks$render(GuiGraphicsIn.of(pose), mouseX, mouseY, partialTick);
    }

    public void ccbtweaks$render(GuiGraphicsIn pose, int mouseX, int mouseY, float partialTick) {}

    @Override
    public boolean mouseClicked(double mouseX, double mouseY, int button) {
        return ccbtweks$mouseClicked(mouseX, mouseY, button);
    }

    public boolean ccbtweks$mouseClicked(double mouseX, double mouseY, int button) {
        return super.mouseClicked(mouseX, mouseY, button);
    }


    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        return ccbtweaks$keyPressed(keyCode, scanCode, modifiers);
    }

    public boolean ccbtweaks$keyPressed(int keyCode, int scanCode, int modifiers) {
        return super.keyPressed(keyCode, scanCode, modifiers);
    }
}
