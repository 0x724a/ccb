package org.infpancakefactory.ccb.tweaks.cross.united.minecraft;

//? >=1.20
import net.minecraft.client.gui.GuiGraphics;

import com.mojang.blaze3d.vertex.*;
import net.minecraft.client.gui.Font;
//? <1.20
//import net.minecraft.client.gui.GuiComponent;
import net.minecraft.client.renderer.texture.TextureAtlasSprite;
import net.minecraft.network.chat.Component;
import net.minecraft.util.FormattedCharSequence;

public class GuiGraphicsIn {

    //? >=1.20 {
    GuiGraphics v;

    private GuiGraphicsIn(GuiGraphics v) {
        this.v = v;
    }

    public static GuiGraphicsIn of(GuiGraphics v) {
        return new GuiGraphicsIn(v);
    }
    //? } <1.20 {
    /*PoseStack v;

    private GuiGraphicsIn(PoseStack v) {
        this.v = v;
    }

    public static GuiGraphicsIn of(PoseStack v) {
        return new GuiGraphicsIn(v);
    }
    *///? }

    //? >=1.20
    public GuiGraphics getGraphics() {
    //? <=1.20
    //public PoseStack getGraphics() {
        return v;
    }

    public GuiGraphicsIn getMethod() {
        return this;
    }

    public PoseStack pose() {
        //? >=1.20
        return v.pose();
        //? <1.20
        //return v;
    }
    //? <1.20 {


    /*public void fill(PoseStack poseStack, int minX, int minY, int maxX, int maxY, int color) {
        GuiComponent.fill(poseStack, minX, minY, maxX, maxY, color);
    }

    public void drawCenteredString(PoseStack poseStack, Font font, String text, int x, int y, int color) {
        GuiComponent.drawCenteredString(poseStack, font, text, x, y, color);
    }

    public void drawCenteredString(PoseStack poseStack, Font font, Component text, int x, int y, int color) {
        GuiComponent.drawCenteredString(poseStack, font, text, x, y, color);
    }

    public void drawCenteredString(PoseStack poseStack, Font font, FormattedCharSequence text, int x, int y, int color) {
        GuiComponent.drawCenteredString(poseStack, font, text, x, y, color);
    }

    public void drawString(PoseStack poseStack, Font font, String text, int x, int y, int color) {
        GuiComponent.drawString(poseStack, font, text, x, y, color);
    }

    public void drawString(PoseStack poseStack, Font font, FormattedCharSequence text, int x, int y, int color) {
        GuiComponent.drawString(poseStack, font, text, x, y, color);
    }

    public void drawString(PoseStack poseStack, Font font, Component text, int x, int y, int color) {
        GuiComponent.drawString(poseStack, font, text, x, y, color);
    }

    public void blit(PoseStack poseStack, int x, int y, int blitOffset, int width, int height, TextureAtlasSprite sprite) {
        GuiComponent.blit(poseStack, x, y, blitOffset, width, height, sprite);
    }
    public void blit(PoseStack poseStack, int x, int y, int blitOffset, float uOffset, float vOffset, int uWidth, int vHeight, int textureHeight, int textureWidth) {
        GuiComponent.blit(poseStack, x, y, blitOffset, uOffset, vOffset, uWidth, vHeight, textureHeight, textureWidth);
    }

    public void blit(PoseStack poseStack, int x, int y, int width, int height, float uOffset, float vOffset, int uWidth, int vHeight, int textureWidth, int textureHeight) {
        GuiComponent.blit(poseStack, x, y, width, height, uOffset, vOffset, uWidth, vHeight, textureWidth, textureHeight);
    }

    public void blit(PoseStack poseStack, int x, int y, float uOffset, float vOffset, int width, int height, int textureWidth, int textureHeight) {
        GuiComponent.blit(poseStack, x, y, uOffset, vOffset, width, height, textureWidth, textureHeight);
    }


    *///? }
}
