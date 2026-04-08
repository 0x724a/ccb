package org.infpancakefactory.ccb.tweaks.client.gui.feature.squarefulhelper;

//? >= 1.20.1
//import net.minecraft.client.gui.GuiGraphics;
//? <1.20.1
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;

import org.infpancakefactory.ccb.tweaks.config.SquarefulHelperConfig;
import org.infpancakefactory.ccb.tweaks.client.feature.squareful.SquarefulSetup;
//? < 1.21.11
import org.jetbrains.annotations.NotNull;

import org.infpancakefactory.ccb.tweaks.client.gui.button.ModCommonButton;

//? >= 1.21.11
//import org.jspecify.annotations.NonNull;

import java.util.ArrayList;


public class SquarefulHelperScreen extends Screen {
    Screen lastScreen;

    ArrayList<Button> buttons = new ArrayList<>();

    public SquarefulHelperScreen(Screen last) {
        super(Component.nullToEmpty("CCB Mod Squareful Helper"));
        lastScreen = last;
    }
    Button exit, startButton;


    public static class ButtonPos {
        public int xPos, yPos, width, height;
        public ButtonPos(int xPos, int yPos, int width, int height) {
            this.xPos = xPos;
            this.yPos = yPos;
            this.width = width;
            this.height = height;
        }
    }
    public ButtonPos buttonPosGet() {
        var xPos = buttons.size() % 2 == 0 ? width / 2 - width / 3 - 20 : width / 2 + 20;
        var yPos = 25 + (buttons.size() / 2) * 25;
        var width = this.width / 3;
        var height = 20;
        return new ButtonPos(xPos, yPos, width, height);
    }

    @Override
    public void init() {
        if (this.lastScreen instanceof SquarefulHelperScreen) {
            this.onClose();
            this.removed();
        }

        if (!buttons.isEmpty()) {
            buttons.clear();
        }

        exit = ModCommonButton.buildFromInit(
                20, height - 40, width / 3, 20,
                Component.nullToEmpty("exit"),
                button -> {
                    this.onClose();
                    this.removed();
                }
        );

        for (int j = 0, configListSize = SquarefulHelperConfig.CONFIG.booleanConfigList.size(); j < configListSize; j++) {
            var b = SquarefulHelperConfig.CONFIG.booleanConfigList.get(j);
            var btnPos = buttonPosGet();
            Button.OnPress btnFunc = button -> {
                if (!b.get()) {
                    b.set(true);
                    button.setMessage(Component.nullToEmpty(b.getPath().get(b.getPath().size() - 1) + ": " + b.get()));
                } else {
                    b.set(false);
                    button.setMessage(Component.nullToEmpty(b.getPath().get(b.getPath().size() - 1) + ": " + b.get()));
                }
            };
            Button btn = ModCommonButton.buildFromInit(
                    btnPos.xPos, btnPos.yPos, btnPos.width, btnPos.height,
                    Component.nullToEmpty(b.getPath().get(b.getPath().size() - 1) + ": " + b.get()),
                    btnFunc
            );

            buttons.add(btn);
        }
        var btnPos = buttonPosGet();

        Button.OnPress startFunc = (Button button) -> {
            button.setMessage(Component.nullToEmpty("start: Action..."));
            {
                if (SquarefulSetup.checkAndSetup())
                    button.setMessage(Component.nullToEmpty("start: done"));
                else
                    button.setMessage(Component.nullToEmpty("start: failed"));
            }
        };

        startButton =  ModCommonButton.buildFromInit(
                btnPos.xPos, btnPos.yPos, btnPos.width, btnPos.height,
                Component.nullToEmpty("startProgress"),
                startFunc
        );

        buttons.add(startButton);

        var clear = ModCommonButton.buildFromInit(
                20, height - 70, width / 3, 20,
                Component.nullToEmpty("clear"),
                button -> {
                    SquarefulSetup.cleanResource();
                    button.setMessage(Component.nullToEmpty("clear: CLEARED"));
                }
        );
        buttons.add(clear);
        addRenderableWidget(clear);

        addRenderableWidget(exit);
        for (Button button : buttons) {
            addRenderableWidget(button);
        }
    }
    @Override
    //? >= 1.21.11
    //public void render(@NonNull GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
    //? < 1.21.11 && >= 1.20.1
    //public void render(@NotNull GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
    //? <1.20.1
    public void render(PoseStack guiGraphics, int mouseX, int mouseY, float partialTick) {
    //? >=1.20.5 && <1.21.11
        //this.renderBackground(guiGraphics, mouseX, mouseY, partialTick);
        //? >= 1.21.11
        //this.renderMenuBackground(guiGraphics);

        //? <1.20.5
        this.renderBackground(guiGraphics);

        for (Button button : buttons) {
            button.render(guiGraphics, mouseX, mouseY, partialTick);
        }

        exit.render(guiGraphics, mouseX, mouseY, partialTick);

    }

    @Override
    public void onClose() {
        super.onClose();
        if (this.minecraft != null) {
            this.minecraft.setScreen(lastScreen);
        }
    }
}

