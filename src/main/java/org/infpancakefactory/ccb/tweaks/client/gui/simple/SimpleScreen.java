package org.infpancakefactory.ccb.tweaks.client.gui.simple;

import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.Font;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.AbstractButton;
import net.minecraft.client.gui.components.EditBox;
import net.minecraft.client.gui.components.Renderable;
import net.minecraft.client.gui.narration.NarrationElementOutput;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.MutableComponent;
import net.minecraft.util.Mth;

import javax.annotation.Nullable;
import java.awt.*;
import java.util.ArrayList;
import java.util.function.Supplier;
import java.util.regex.Pattern;

public class SimpleScreen extends Screen {

    public static class CustomButton extends AbstractButton {

        /*public CustomButton(int x, int y, int width, int height, Component message) {
            super(x, y, width, height, message);
        }*/

        OnPress onPress;
        CreateNarration createNarration;

        public CustomButton(
                int x, int y, int width, int height, Component message, OnPress onPress, CreateNarration createNarration
        ) {
            super(x, y, width, height, message);
            this.onPress = onPress;
            this.createNarration = createNarration;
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
        protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
            Minecraft minecraft = Minecraft.getInstance();
            guiGraphics.setColor(1.0F, 1.0F, 1.0F, this.alpha);
            RenderSystem.enableBlend();
            RenderSystem.enableDepthTest();
            //guiGraphics.blitSprite(SPRITES_THIS.get(this.active, this.isHoveredOrFocused()), this.getX(), this.getY(), this.getWidth(), this.getHeight());
            guiGraphics.setColor(1.0F, 1.0F, 1.0F, 1.0F);

            guiGraphics.fill(
                    this.getX() + 3, this.getY() + 3,
                    this.getX() + this.getWidth() - 3,
                    this.getY() + this.getHeight() - 3,
                    0,
                    Color.GRAY.getRGB()
            );

            guiGraphics.fill(
                    this.getX(), this.getY(),
                    this.getX() + this.getWidth(),
                    this.getY() + 3, 0,
                    Color.WHITE.getRGB()
            );
            guiGraphics.fill(
                    this.getX(),
                    this.getY() + this.getHeight() - 3,
                    this.getX() + this.getWidth(),
                    this.getY() + this.getHeight(), 0,
                    Color.WHITE.getRGB()
            );

            guiGraphics.fill(
                    this.getX(), this.getY(),
                    this.getX() + 3,
                    this.getY() + this.getHeight(), 0,
                    Color.WHITE.getRGB()
            );
            guiGraphics.fill(
                    this.getX() + this.getWidth() - 3,
                    this.getY(),
                    this.getX() + this.getWidth(),
                    this.getY() + this.getHeight(), 0,
                    Color.WHITE.getRGB()
            );


            int i = getFGColor();
            this.renderString(guiGraphics, minecraft.font, i | Mth.ceil(this.alpha * 255.0F) << 24);
        }
    }

    public static class ConfigOptionClick extends AbstractButton {

        /*public CustomButton(int x, int y, int width, int height, Component message) {
            super(x, y, width, height, message);
        }*/

        OnPress onPress;
        CreateNarration createNarration;

        public ConfigOptionClick(
                int x, int y, int width, int height, Component message, OnPress onPress, CreateNarration createNarration
        ) {
            super(x, y, width, height, message);
            this.onPress = onPress;
            this.createNarration = createNarration;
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
        protected void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
            Minecraft minecraft = Minecraft.getInstance();
            guiGraphics.setColor(1.0F, 1.0F, 1.0F, this.alpha);
            RenderSystem.enableBlend();
            RenderSystem.enableDepthTest();
            //guiGraphics.blitSprite(SPRITES_THIS.get(this.active, this.isHoveredOrFocused()), this.getX(), this.getY(), this.getWidth(), this.getHeight());
            guiGraphics.setColor(1.0F, 1.0F, 1.0F, 1.0F);

            guiGraphics.fill(
                    this.getX() + 3, this.getY() + 3,
                    this.getX() + this.getWidth() - 3,
                    this.getY() + this.getHeight() - 3,
                    0,
                    Color.GRAY.getRGB()
            );

            guiGraphics.fill(
                    this.getX(), this.getY(),
                    this.getX() + this.getWidth(),
                    this.getY() + 3, 0,
                    Color.WHITE.getRGB()
            );
            guiGraphics.fill(
                    this.getX(),
                    this.getY() + this.getHeight() - 3,
                    this.getX() + this.getWidth(),
                    this.getY() + this.getHeight(), 0,
                    Color.WHITE.getRGB()
            );

            guiGraphics.fill(
                    this.getX(), this.getY(),
                    this.getX() + 3,
                    this.getY() + this.getHeight(), 0,
                    Color.WHITE.getRGB()
            );
            guiGraphics.fill(
                    this.getX() + this.getWidth() - 3,
                    this.getY(),
                    this.getX() + this.getWidth(),
                    this.getY() + this.getHeight(), 0,
                    Color.WHITE.getRGB()
            );


            int i = getFGColor();
            this.renderString(guiGraphics, minecraft.font, i | Mth.ceil(this.alpha * 255.0F) << 24);
        }
    }

    public static class CustomEditBox extends EditBox {

        public CustomEditBox(Font font, int width, int height, Component message) {
            super(font, width, height, message);
        }

        public CustomEditBox(Font font, int x, int y, int width, int height, Component message) {
            super(font, x, y, width, height, null, message);
        }

        public CustomEditBox(Font font, int x, int y, int width, int height, @Nullable EditBox editBox, Component message) {
            this(font, x, y, width, height, message);
            if (editBox != null) {
                this.setValue(editBox.getValue());
            }
        }


        @Override
        public void renderWidget(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
            super.renderWidget(guiGraphics, mouseX, mouseY, partialTick);
        }
    }

    public static class InputStruct<T> {
        T configValue;
        String id;
        Component translateName;
        public InputStruct(T configValue) {
            this.configValue = configValue;
        }
    }

    public static class InputSturctString extends InputStruct<String> {
        public InputSturctString(String configValue) {
            super(configValue);
        }
    }


    public static class InputSturctBool extends InputStruct<Boolean> {
        public InputSturctBool(Boolean configValue) {
            super(configValue);
        }
    }

    ArrayList<InputStruct> list = new ArrayList<>();

    ArrayList<Renderable> allConfigOption = new ArrayList<>();

    public SimpleScreen(Component title, Screen last) {
        super(title);
    }

    CustomButton exit;

    CustomEditBox edit;

    public void add(InputStruct struct) {
        list.add(struct);
    }

    public int getUnit() {
        return this.width / 64;
    }

    @Override
    protected void init() {

        exit = new CustomButton(
                3 * getUnit(), 3 * getUnit(), 5 * getUnit(),5 * getUnit(),
                Component.nullToEmpty("x"), x -> { onClose(); removed(); }, Supplier::get
        );

        edit = new CustomEditBox(
                Minecraft.getInstance().font,10 * getUnit(), 3 * getUnit(),
                15 * getUnit(), 5 * getUnit(), Component.nullToEmpty("🔍 Search for anything.")
        );

        addRenderableWidget(exit);
        addRenderableWidget(edit);
    }

    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {

        Pattern pattern = Pattern.compile(
                ".*" + Pattern.quote(edit.getValue()) + ".*",
                Pattern.CASE_INSENSITIVE
        );

        this.renderMenuBackground(guiGraphics);

        exit.render(guiGraphics, mouseX, mouseY, partialTick);
        edit.render(guiGraphics, mouseX, mouseY, partialTick);
    }

    @Override
    public void tick() {
        super.tick();
    }

    @Override
    public boolean keyPressed(int keyCode, int scanCode, int modifiers) {
        return super.keyPressed(keyCode, scanCode, modifiers);
    }



    @Override
    public void removed() {
        super.removed();
    }

    @Override
    public void onClose() {
        super.onClose();
    }

    public interface CreateNarration {
        MutableComponent createNarrationMessage(Supplier<MutableComponent> messageSupplier);
    }

    public interface OnPress {
        void onPress(AbstractButton button);
    }
}
