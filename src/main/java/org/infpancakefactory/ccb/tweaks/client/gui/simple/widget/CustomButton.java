package org.infpancakefactory.ccb.tweaks.client.gui.simple.widget;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import net.minecraft.util.Mth;
import org.infpancakefactory.ccb.tweaks.client.gui.simple.CreateNarration;
import org.infpancakefactory.ccb.tweaks.client.gui.simple.OnPress;
import org.infpancakefactory.ccb.tweaks.compat.minecraft.GuiGraphicsIn;

import java.awt.*;
import java.util.function.Supplier;

public class CustomButton extends CustomAbstractButton {

    /*public CustomButton(int x, int y, int width, int height, Component message) {
        super(x, y, width, height, message);
    }*/

    OnPress<CustomButton> onPress;
    CreateNarration createNarration;

    public CustomButton(
            int x, int y, int width, int height, Component message, OnPress<CustomButton> onPress, CreateNarration createNarration
    ) {
        super(x, y, width, height, message);
        this.onPress = onPress;
        this.createNarration = createNarration;
    }

    public void setXYWH(int x, int y, int width, int height) {
        this.setX(x);
        this.setY(y);
        this.setWidth(width);
        this.setHeight(height);
    }

    public static CustomButton of(Component message, OnPress<CustomButton> onPress) {
        return new CustomButton(0,0,0,0, message, onPress, Supplier::get);
    }

    @Override
    public void onPress() {
        this.onPress.onPress(this);
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
        this.defaultButtonNarrationText(narrationElementOutput);
    }

    @Override
    public void ccbtweaks$renderWidget(GuiGraphicsIn guiGraphics, int mouseX, int mouseY, float partialTick) {
        Minecraft minecraft = Minecraft.getInstance();
        guiGraphics.getGraphics().setColor(1.0F, 1.0F, 1.0F, this.alpha);
        RenderSystem.enableBlend();
        RenderSystem.enableDepthTest();
        //guiGraphics.blitSprite(SPRITES_THIS.get(this.active, this.isHoveredOrFocused()), this.getX(), this.getY(), this.getWidth(), this.getHeight());
        guiGraphics.getGraphics().setColor(1.0F, 1.0F, 1.0F, 1.0F);


        int colorFill;
        int color;

        if (isActive() && isHoveredOrFocused()) {
            colorFill = Color.LIGHT_GRAY.getRGB();
            color = Color.YELLOW.getRGB();
        } else if (!isActive()) {
            colorFill = Color.BLACK.getRGB();
            color = Color.RED.getRGB();
        } else {
            colorFill = Color.DARK_GRAY.getRGB();
            color = Color.CYAN.getRGB();
        }

        guiGraphics.getGraphics().fill(
                this.getX() + 3, this.getY() + 3,
                this.getX() + this.getWidth() - 3,
                this.getY() + this.getHeight() - 3,
                0,
                colorFill
        );

        guiGraphics.getGraphics().fill(
                this.getX(), this.getY(),
                this.getX() + this.getWidth(),
                this.getY() + 3, 0,
                color
        );
        guiGraphics.getGraphics().fill(
                this.getX(),
                this.getY() + this.getHeight() - 3,
                this.getX() + this.getWidth(),
                this.getY() + this.getHeight(), 0,
                color
        );

        guiGraphics.getGraphics().fill(
                this.getX(), this.getY(),
                this.getX() + 3,
                this.getY() + this.getHeight(), 0,
                color
        );
        guiGraphics.getGraphics().fill(
                this.getX() + this.getWidth() - 3,
                this.getY(),
                this.getX() + this.getWidth(),
                this.getY() + this.getHeight(), 0,
                color
        );


        int i = this.active ? 16777215 : 10526880;
        this.renderString(guiGraphics.getGraphics(), minecraft.font, i | Mth.ceil(this.alpha * 255.0F) << 24);
    }
}
