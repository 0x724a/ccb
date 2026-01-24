package org.infpancakefactory.ccb.tweaks.config;
//? < 1.21.11
import net.minecraft.Util;
//? >= 1.21.11
//import net.minecraft.util.Util;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
//? neoforge

import net.neoforged.fml.loading.FMLPaths;
//? neoforge || fabric {
import net.neoforged.neoforge.common.ModConfigSpec;
//? }
//? legacyforge {
/*import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.loading.FMLPaths;
*///? }
import org.infpancakefactory.ccb.tweaks.CommonEntrypoint;
import org.infpancakefactory.ccb.tweaks.feature.squareful.SquarefulSetup;

import java.util.ArrayList;

public class ConfigScreen extends Screen {
    Screen lastScreen;

    ArrayList<Button> buttons = new ArrayList<>();

    public ConfigScreen(Screen last) {
        super(Component.literal("CCB Mod Setting"));
        lastScreen = last;
    }

    /*int renderIndex = 0;
    int renderMax = 10;*/
    //? neoforge || fabric
    public void createButton(String name, ModConfigSpec.BooleanValue value) {
    //? legacyforge
    //public void createButton(String name, ForgeConfigSpec.BooleanValue value) {
        var size = buttons.size() - 2;
        var xPos = size % 2 == 0 ? width / 2 - width / 3 - 20 : width / 2 + 20;
        var yPos = 25 + (size / 2) * 25;
        Button btn = Button.builder(Component.literal(name + ": " + value.get()), button -> {
                    value.set(!value.get());
                    value.save();
                    button.setMessage(Component.literal(name + ": " + value.get()));
                })
                .bounds(xPos, yPos, width / 3, 20)
                .build();
        buttons.add(btn);
    }
    @Override
    public void init() {
        if (!buttons.isEmpty()) {
            buttons.clear();
        }
        var exit = Button.builder(Component.literal("exit"), button -> {
                    this.onClose();
                    this.removed();
                })
                .bounds(20, height - 40, width / 3, 20)
                .build();
        var clear = Button.builder(Component.literal("clear"), button -> {
                    SquarefulSetup.resourceClean();
                    button.setMessage(Component.literal("clear: CLEARED"));
                })
                .bounds(20, height - 70, width / 3, 20)
                .build();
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

    @Override
    public void onClose() {
        super.onClose();
        if (this.minecraft != null) {
            this.minecraft.setScreen(lastScreen);
        }
    }
}

