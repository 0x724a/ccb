package org.infpancakefactory.ccb.tweaks.squareful.helper;

import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.infpancakefactory.ccb.tweaks.MainEntrypoint;
import org.infpancakefactory.ccb.tweaks.lib.Fs;
import org.infpancakefactory.ccb.tweaks.squareful.SquarefulSetup;

import java.util.ArrayList;
import java.util.List;

public class SquarefulHelperScreen extends Screen {
    Screen lastScreen;

    ArrayList<Button> buttons = new ArrayList<>();

    public SquarefulHelperScreen(Screen last) {
        super(Component.literal("CCB Mod Squareful Helper"));
        lastScreen = last;
    }

    boolean squareful_3dModelLess_start;

    Button exit, squareful_3dModelLess, startButton, downloadPack;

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

    public static class ConfigValue {
        public String name;
        public Boolean setting;
        public ConfigValue(String name, Boolean setting) {
            this.name = name;
            this.setting = setting;
        }
    }

    public static ArrayList<ConfigValue> configList = new ArrayList<>();

    @Override
    public void init() {
        configList.clear();
        if (!buttons.isEmpty()) {
            buttons.clear();
        }

        exit = Button.builder(Component.literal("exit"), button -> {
                    this.onClose();
                    this.removed();
                })
                .bounds(20, height - 40, width / 3, 20)
                .tooltip(Tooltip.create(Component.literal("exit")))
                .build();
        configList.addAll(List.of(
                new ConfigValue("3dModelLess", true),
                new ConfigValue("glassNoHorizontalLine", true),
                new ConfigValue("flowerArmor", true),
                new ConfigValue("tinyItemFrame", true),
                new ConfigValue("lightColor", true),
                new ConfigValue("hollowShulker", true),
                new ConfigValue("altPainting", true)
        ));
        for (int j = 0, configListSize = configList.size(); j < configListSize; j++) {
            ConfigValue b = configList.get(j);
            var btnPos = buttonPosGet();
            var btn = Button.builder(Component.literal(b.name + ": " + b.setting), button -> {
                        if (!b.setting) {
                            b.setting = true;
                            button.setMessage(Component.literal(b.name + ": "  + b.setting));
                        } else {
                            b.setting = false;
                            button.setMessage(Component.literal(b.name + ": "  + b.setting));
                        }
                    })
                    .bounds(btnPos.xPos, btnPos.yPos, btnPos.width, btnPos.height)
                    .tooltip(Tooltip.create(Component.literal(b.name)))
                    .build();
            configList.set(j, b);
            buttons.add(btn);
        }
        var btnPos = buttonPosGet();
        startButton = Button.builder(Component.literal("startProgress"), button -> {
                    if (
                            Fs.isFileExists(
                                    "/squareful/main_pack.zip"
                            ) && Fs.isFileExists(
                                    "/squareful/flowerArmor.zip"
                            ) && Fs.isFileExists(
                                    "/squareful/tinyItemFrame.zip"
                            ) && Fs.isFileExists(
                                    "/squareful/lightColor.zip"
                            ) && Fs.isFileExists(
                                    "/squareful/hollowShulker.zip"
                            ) && Fs.isFileExists(
                                    "/squareful/altPainting.zip"
                            )
                    ) {
                        button.setMessage(Component.literal("startProgress: Action..."));

                        ArrayList<Integer> feature = new ArrayList<>();

                        if (configList.get(0).setting)
                            feature.add(3000);
                        if (configList.get(1).setting)
                            feature.add(8000);
                        if (configList.get(2).setting)
                            feature.add(1100);
                        if (configList.get(3).setting)
                            feature.add(1200);
                        if (configList.get(4).setting)
                            feature.add(1300);
                        if (configList.get(5).setting)
                            feature.add(1400);
                        if (configList.get(6).setting)
                            feature.add(1500);

                        //? 1.20.1
                        //feature.add(10012001);
                        //? 1.19.2
                        //feature.add(10011902);
                        //? 1.18.2
                        //feature.add(10011802);

                        SquarefulSetup.setup(feature);

                        button.setMessage(Component.literal("startProgress: done"));
                    } else {
                        button.setMessage(Component.literal("startProgress: packNotFound"));
                        MainEntrypoint.LOG.error("" + Fs.isFileExists(
                                "/squareful/main_pack.zip"
                        ) + Fs.isFileExists(
                                "/squareful/flowerArmor.zip"
                        ) + Fs.isFileExists(
                                "/squareful/tinyItemFrame.zip"
                        ) + Fs.isFileExists(
                                "/squareful/lightColor.zip"
                        ) + Fs.isFileExists(
                                "/squareful/hollowShulker.zip"
                        ) + Fs.isFileExists(
                                "/squareful/altPainting.zip"
                        ));
                    }
                })
                .bounds(btnPos.xPos, btnPos.yPos, btnPos.width, btnPos.height)
                .tooltip(Tooltip.create(Component.literal("startProgress")))
                .build();
        buttons.add(startButton);
        btnPos = buttonPosGet();
        downloadPack = Button.builder(Component.literal("downloadPack"), button -> {
                    SquarefulSetup.downloadPath();
                })
                .bounds(btnPos.xPos, btnPos.yPos, btnPos.width, btnPos.height)
                .tooltip(Tooltip.create(Component.literal("downloadPack")))
                .build();
        buttons.add(downloadPack);


        addRenderableWidget(exit);
        for (Button button : buttons) {
            addRenderableWidget(button);
        }

    }
    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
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

