package org.infpancakefactory.ccb.tweaks.cross.united.minecraft;

//? >=1.20
//import net.minecraft.client.gui.GuiGraphics;

import com.mojang.blaze3d.vertex.PoseStack;

public class GuiGraphicsIn {

    //? >=1.20 {
    /*GuiGraphics v;

    private GuiGraphicsIn(GuiGraphics v) {
        this.v = v;
    }

    public static GuiGraphicsIn of(GuiGraphics v) {
        return new GuiGraphicsIn(v);
    }
    *///? } <1.20 {
    PoseStack v;

    private GuiGraphicsIn(PoseStack v) {
        this.v = v;
    }

    public static GuiGraphicsIn of(PoseStack v) {
        return new GuiGraphicsIn(v);
    }
    //? }

    //? >=1.20
    //public GuiGraphics getGraphics() {
    //? <=1.20
    public PoseStack getGraphics() {
        return v;
    }

    public GuiGraphicsIn getMethod() {
        return this;
    }
    public PoseStack pose() {
        //? >=1.20
        //return v.pose();
        //? <1.20
        return v;
    }
}
