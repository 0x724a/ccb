package org.infpancakefactory.ccb.tweaks.client.gui.guicreator;

//? >1.20
//import net.minecraft.client.gui.GuiGraphics;
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

public class GuiCreatorGeneralScreen <T> extends Screen {

    T dataUpdateStruct;

    protected GuiCreatorGeneralScreen(Component title) {
        super(title);
    }

    @Override
    protected void init() {
        super.init();
    }

    @Override
    //? >=1.20
    //public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
    //? <1.20
    public void render(PoseStack guiGraphics, int mouseX, int mouseY, float partialTick) {
        super.render(guiGraphics, mouseX, mouseY, partialTick);
    }

    @Override
    public void tick() {
        super.tick();
    }

    @Override
    public void removed() {
        super.removed();
    }


}
