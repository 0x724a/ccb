package org.infpancakefactory.ccb.tweaks.client.gui.simple.widget;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.network.chat.Component;
import org.infpancakefactory.ccb.tweaks.client.gui.simple.CreateNarration;
import org.infpancakefactory.ccb.tweaks.client.gui.simple.OnPress;
import org.infpancakefactory.ccb.tweaks.client.gui.simple.inputstruct.InputStruct;
import org.infpancakefactory.ccb.tweaks.compat.minecraft.GuiGraphicsIn;

import java.awt.*;
import java.util.function.Supplier;

public class CustomOptionDisplay extends CustomAbstractButton {

    public InputStruct struct;

    OnPress<CustomOptionDisplay> onPress;
    CreateNarration createNarration;

    Component translationKey;
    Component description;
    Component displayValue;

    private CustomOptionDisplay(
            Component message, OnPress<CustomOptionDisplay> onPress, CreateNarration createNarration
    ) {
        super(0, 0, 0, 0, message);
        this.onPress = onPress;
        this.createNarration = createNarration;
    }

    public static CustomOptionDisplay create(
            InputStruct struct, OnPress<CustomOptionDisplay> onPress
    ) {
        var a = new CustomOptionDisplay(
                Component.nullToEmpty(
                        struct.getId()
                ), onPress,
                Supplier::get
        );
        a.struct = struct;
        a.translationKey = struct.getTranslateName();
        a.description = struct.getTooltipTranslateName();
        a.displayValue = Component.nullToEmpty(struct.getConfigValue().toString());
        return a;
    }

    @Override
    public void onPress() {
        this.onPress.onPress(this);
    }

    @Override
    protected void updateWidgetNarration(NarrationElementOutput narrationElementOutput) {
        this.defaultButtonNarrationText(narrationElementOutput);
    }

    public int unitOf(int i) {
        return i * this.getHeight() / 32;
    }

    public int unitOfX(int i) {
        return i * this.getWidth() / 32;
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

        guiGraphics.getMethod().fill(
                this.getX() + 3, this.getY() + 3,
                this.getX() + this.getWidth() - 3,
                this.getY() + this.getHeight() - 3,
                0,
                colorFill
        );

        guiGraphics.getMethod().fill(
                this.getX(), this.getY(),
                this.getX() + this.getWidth(),
                this.getY() + 3, 0,
                color
        );
        guiGraphics.getMethod().fill(
                this.getX(),
                this.getY() + this.getHeight() - 3,
                this.getX() + this.getWidth(),
                this.getY() + this.getHeight(), 0,
                color
        );

        guiGraphics.getMethod().fill(
                this.getX(), this.getY(),
                this.getX() + 3,
                this.getY() + this.getHeight(), 0,
                color
        );
        guiGraphics.getMethod().fill(
                this.getX() + this.getWidth() - 3,
                this.getY(),
                this.getX() + this.getWidth(),
                this.getY() + this.getHeight(), 0,
                color
        );


        int i = this.active ? 16777215 : 10526880;
        // config id
        guiGraphics.getMethod().enableScissor(
                this.getX() + unitOf(3),
                this.getY() + unitOf(3),
                this.getX() + this.getWidth() - unitOf(3),
                this.getY() + unitOf(20)
        );
        guiGraphics.pose().pushPose();
        guiGraphics.pose().scale(1.4f, 1.4f, 1.4f);
        guiGraphics.pose().translate(
                (this.getX() + unitOf(3)) / 1.4f,
                (this.getY() + unitOf(3)) / 1.4f, 0
        );
        guiGraphics.getMethod().drawString(
                minecraft.font, this.getMessage().getString() + " | " + this.translationKey.getString(),
                /*this.getX() + unitOf(3),
                this.getY() + unitOf(3),*/0, 0,
                i, true
        );
        guiGraphics.pose().popPose();
        guiGraphics.getMethod().disableScissor();

        // config description
        guiGraphics.getMethod().enableScissor(
                this.getX() + unitOf(3),
                this.getY() + unitOf(20),
                this.getX() + unitOfX(24),
                this.getY() + unitOf(30)
        );
        guiGraphics.getMethod().drawString(
                minecraft.font, this.description.getString(),
                this.getX() + unitOf(3),
                this.getY() + unitOf(20), i, true
        );
        guiGraphics.getMethod().disableScissor();

        // config value
        guiGraphics.getMethod().enableScissor(
                this.x + unitOfX(24),
                this.y + unitOf(20),
                this.x + this.getWidth() - unitOf(3),
                this.y + this.getHeight() - unitOf(3)
        );
        guiGraphics.getMethod().drawString(
                minecraft.font, this.displayValue.getString(),
                this.getX() + unitOfX(24),
                this.getY() + unitOf(20), i, true
        );
        guiGraphics.getMethod().disableScissor();

        //this.renderString(guiGraphics, minecraft.font, i | Mth.ceil(this.alpha * 255.0F) << 24);
    }

    public InputStruct getStruct() {
        return struct;
    }

    @Override
    public void updateNarration(NarrationElementOutput narrationElementOutput) {

    }
}
