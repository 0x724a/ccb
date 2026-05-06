package org.infpancakefactory.ccb.tweaks.cross.united.minecraft;

import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.Font;
//? >1.20
//import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.events.GuiEventListener;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.FormattedText;
import net.minecraft.network.chat.Style;
import net.minecraft.util.FormattedCharSequence;
import net.minecraft.world.inventory.tooltip.TooltipComponent;
import net.minecraft.world.item.ItemStack;
import org.jetbrains.annotations.Nullable;

import java.util.List;
import java.util.Optional;

public class ModAbstractScreen extends Screen {
    protected ModAbstractScreen(Component title) {
        super(title);
    }

    @Override
    public void init() {
        super.init();
    }

    //? <1.20 {
    @Override
    public void render(PoseStack poseStack, int mouseX, int mouseY, float partialTick) {
        super.render(poseStack, mouseX, mouseY, partialTick);
        renderIn(GuiGraphicsIn.of(poseStack), mouseX, mouseY, partialTick);
    }
    //? } else {
    /*@Override
    public void render(GuiGraphics g, int mouseX, int mouseY, float partialTick) {
        renderIn(GuiGraphicsIn.of(g), mouseX, mouseY, partialTick);
        super.render(g, mouseX, mouseY, partialTick);
    }
    *///? }

    public void renderIn(GuiGraphicsIn poseStack, int mouseX, int mouseY, float partialTick) {}

    public void renderBackgroundIn(GuiGraphicsIn guiGraphics, int mouseX, int mouseY, float partialTick) {
        //? >1.20
        //super.renderBackground(guiGraphics.getGraphics(), mouseX, mouseY, partialTick);
        //? <1.20
        super.renderBackground(guiGraphics.getGraphics());
    }
}
