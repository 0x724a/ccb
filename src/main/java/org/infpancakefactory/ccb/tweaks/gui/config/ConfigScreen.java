package org.infpancakefactory.ccb.tweaks.gui.config;
//? < 1.21.11 {
import com.mojang.blaze3d.vertex.PoseStack;
import net.minecraft.Util;
//? } else
//import net.minecraft.util.Util;
//? >= 1.20.1
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
//? neoforge

import net.neoforged.fml.loading.FMLPaths;
//? neoforge || (>= 1.20.2 && fabric) {
import net.neoforged.neoforge.common.ModConfigSpec;
//? } else {
/*import net.minecraft.network.chat.MutableComponent;
import net.minecraftforge.common.ForgeConfigSpec;

*///? }
//? legacyforge
//import net.minecraftforge.fml.loading.FMLPaths;
import org.infpancakefactory.ccb.tweaks.CommonEntrypoint;
import org.infpancakefactory.ccb.tweaks.config.ClientConfig;
import org.infpancakefactory.ccb.tweaks.feature.squareful.SquarefulSetup;
import org.infpancakefactory.ccb.tweaks.gui.button.ModCommonButton;

import java.util.ArrayList;
import java.util.function.Supplier;

public class ConfigScreen extends Screen {
    Screen lastScreen;

    ArrayList<Button> buttons = new ArrayList<>();

    public ConfigScreen(Screen last) {
        super(Component.nullToEmpty("CCB Mod Setting"));
        lastScreen = last;
    }

    /*int renderIndex = 0;
    int renderMax = 10;*/
    //? neoforge || (>= 1.20.2 && fabric) {
    public void createButton(String name, ModConfigSpec.BooleanValue value) {
    //? } else
    //public void createButton(String name, ForgeConfigSpec.BooleanValue value) {
        var size = buttons.size() - 2;
        var xPos = size % 2 == 0 ? width / 2 - width / 3 - 20 : width / 2 + 20;
        var yPos = 25 + (size / 2) * 25;
        Button btn = ModCommonButton.buildFromInit(
                xPos,
                yPos,
                width / 3,
                20,
                Component.nullToEmpty(name + ": " + value.get()),
                button -> {
                    value.set(!value.get());
                    value.save();
                    button.setMessage(Component.nullToEmpty(name + ": " + value.get()));
                }
        );
//        Button btn = Button.builder(Component.nullToEmpty(name + ": " + value.get()), button -> {
//                    value.set(!value.get());
//                    value.save();
//                    button.setMessage(Component.nullToEmpty(name + ": " + value.get()));
//                })
//                .bounds(xPos, yPos, width / 3, 20)
//                .build();
        buttons.add(btn);
    }
    @Override
    public void init() {
        if (!buttons.isEmpty()) {
            buttons.clear();
        }
        var exit = ModCommonButton.buildFromInit(
                20, height - 40, width / 3, 20,
                Component.nullToEmpty("exit"),
                button -> {
                    this.onClose();
                    this.removed();
                }
        );

        var clear = ModCommonButton.buildFromInit(
                20, height - 70, width / 3, 20,
                Component.nullToEmpty("clear"),
                button -> {
                    SquarefulSetup.resourceClean();
                    button.setMessage(Component.nullToEmpty("clear: CLEARED"));
                }
        );

//        var exit = Button.builder(Component.nullToEmpty("exit"), button -> {
//                    this.onClose();
//                    this.removed();
//                })
//                .bounds(20, height - 40, width / 3, 20)
//                .build();
//        var clear = Button.builder(Component.literal("clear"), button -> {
//                    SquarefulSetup.resourceClean();
//                    button.setMessage(Component.literal("clear: CLEARED"));
//                })
//                .bounds(20, height - 70, width / 3, 20)
//                .build();
        //? (neoforge || legacyforge) {
        var openConfig = Button.builder(Component.literal("openConfigFile"), button -> {
                    Util.getPlatform().openFile(
                            FMLPaths.CONFIGDIR.get().resolve(CommonEntrypoint.MOD_ID + "-client.toml").toFile());
                })
                .bounds(width - width / 3 - 20, height - 40, width / 3, 20)
                .build();

        buttons.add(openConfig);
        addRenderableWidget(openConfig);
        //? }
        buttons.add(exit);
        buttons.add(clear);

        for (var config : ClientConfig.CONFIG.booleanConfigList) {
            createButton(config.getPath().get(config.getPath().size() - 1), config);
        }

        addRenderableWidget(exit);
        addRenderableWidget(clear);

        for (Button button : buttons) {
            addRenderableWidget(button);
        }
    }
    //? >= 1.20.1 {
    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {

        //? >=1.20.5
        this.renderBackground(guiGraphics, mouseX, mouseY, partialTick);
        //? <1.20.5
        //this.renderBackground(guiGraphics);

        for (Button button : buttons) {
            button.render(guiGraphics, mouseX, mouseY, partialTick);
        }

    }
    //? } else {
    /*@Override
    public void render(PoseStack poseStack, int mouseX, int mouseY, float partialTick) {
        super.render(poseStack, mouseX, mouseY, partialTick);

        this.renderBackground(poseStack);

        for (Button button : buttons) {
            button.render(poseStack, mouseX, mouseY, partialTick);
        }
    }
    *///? }
    @Override
    public void onClose() {
        super.onClose();
        if (this.minecraft != null) {
            this.minecraft.setScreen(lastScreen);
        }
    }
}

