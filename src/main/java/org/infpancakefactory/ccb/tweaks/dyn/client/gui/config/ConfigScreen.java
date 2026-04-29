package org.infpancakefactory.ccb.tweaks.dyn.client.gui.config;

//? < 1.21.11 {
//? } else
//import net.minecraft.util.Util;
//? >= 1.20.1
//import net.minecraft.client.gui.GuiGraphics;
//? <1.20.1
import com.mojang.blaze3d.vertex.PoseStack;

import net.minecraft.Util;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
//? neoforge
//import net.neoforged.fml.loading.FMLPaths;
//? neoforge || (>= 1.20.2 && fabric) {
/*import net.neoforged.neoforge.common.ModConfigSpec;
*///? } else {
import net.minecraftforge.common.ForgeConfigSpec;
//? }
//? legacyforge
import net.minecraftforge.fml.loading.FMLPaths;

import org.infpancakefactory.ccb.tweaks.CommonEntrypoint;
import org.infpancakefactory.ccb.tweaks.statics.config.ClientConfig;
import org.infpancakefactory.ccb.tweaks.dyn.client.squarefulhelper.SquarefulSetup;
import org.infpancakefactory.ccb.tweaks.dyn.client.gui.button.ModCommonButton;

import java.util.ArrayList;
import java.util.List;

public class ConfigScreen extends Screen {
    Screen lastScreen;


    List<Button> btn = new ArrayList<>();
    List<Button> constBtn = new ArrayList<>();

    public ConfigScreen(Screen last) {
        super(Component.nullToEmpty("CCB Mod Setting"));
        lastScreen = last;
    }

    /*int renderIndex = 0;
    int renderMax = 10;*/
    //? neoforge || (>= 1.20.2 && fabric) {
    /*public void createButton(String name, ModConfigSpec.BooleanValue value) {
    *///? } else
    public void createButton(String name, ForgeConfigSpec.BooleanValue value) {
        var size = btn.size();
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
        this.btn.add(btn);
    }

    @Override
    public void init() {
        if (!btn.isEmpty()) {
            btn.clear();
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
                    SquarefulSetup.cleanResource();
                    button.setMessage(Component.nullToEmpty("clear: CLEARED"));
                }
        );

        //? (neoforge || legacyforge) {
        var openConfig = Button.builder(Component.literal("openConfigFile"), button -> {
                    Util.getPlatform().openFile(
                            FMLPaths.CONFIGDIR.get().resolve(CommonEntrypoint.MOD_ID + "-client.toml").toFile());
                })
                .bounds(width - width / 3 - 20, height - 40, width / 3, 20)
                .build();

        constBtn.add(openConfig);
        addRenderableWidget(openConfig);
        //? }
        constBtn.add(exit);
        constBtn.add(clear);

        for (var config : ClientConfig.CONFIG.booleanConfigList) {
            createButton(config.getPath().get(config.getPath().size() - 1), config);
        }

        for (Button button : btn) {
            addRenderableWidget(button);
        }
        for (Button button : constBtn) {
            addRenderableWidget(button);
        }

    }
    //? >= 1.20.1 {
    /*@Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {

        //? >=1.20.5
        //this.renderBackground(guiGraphics, mouseX, mouseY, partialTick);
        //? <1.20.5
        this.renderBackground(guiGraphics);

        for (Button button : btn) {
            button.render(guiGraphics, mouseX, mouseY, partialTick);
        }

        for (Button button : constBtn) {
            button.render(guiGraphics, mouseX, mouseY, partialTick);
        }

    }
    *///? } else {
    @Override
    public void render(PoseStack poseStack, int mouseX, int mouseY, float partialTick) {
        super.render(poseStack, mouseX, mouseY, partialTick);

        this.renderBackground(poseStack);

        for (Button button : btn) {
            button.render(poseStack, mouseX, mouseY, partialTick);
        }
    }
    //? }
    @Override
    public void onClose() {
        super.onClose();
        if (this.minecraft != null) {
            this.minecraft.setScreen(lastScreen);
        }
    }
}

