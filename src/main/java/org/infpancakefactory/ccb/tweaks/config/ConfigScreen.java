package org.infpancakefactory.ccb.tweaks.config;

import net.minecraft.Util;
import net.minecraft.client.gui.GuiGraphics;
import net.minecraft.client.gui.components.Button;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
//? neoforge {
import net.neoforged.fml.loading.FMLPaths;
import net.neoforged.neoforge.common.ModConfigSpec;
//? }
//? legacyforge {
/*//import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.fml.loading.FMLPaths;*/
//? }
import org.infpancakefactory.ccb.tweaks.MainEntrypoint;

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
    //? neoforge
    public void createButton(String name, ModConfigSpec.BooleanValue value) {
    //? legacyforge
    //public void createButton(String name, ForgeConfigSpec.BooleanValue value) {
        var xPos = buttons.size() % 2 == 0 ? width / 2 - width / 3 - 20 : width / 2 + 20;
        var yPos = 25 + (buttons.size() / 2) * 25;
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
                .tooltip(Tooltip.create(Component.literal("exit")))
                .build();
        var openConfig = Button.builder(Component.literal("openConfigFile"), button -> {
                    Util.getPlatform().openFile(
                            FMLPaths.CONFIGDIR.get().resolve(MainEntrypoint.MOD_ID + "-client.toml").toFile());
                })
                .bounds(width - width / 3 - 20, height - 40, width / 3, 20)
                .tooltip(Tooltip.create(Component.literal("openConfigFile")))
                .build();

        buttons.add(openConfig);
        buttons.add(exit);

        for (var config : ClientConfig.CONFIG.booleanConfigList) {
            createButton(config.getPath().get(config.getPath().size() - 1), config);
        }

        /*next = Button.builder(Component.literal("next"), button -> {
                    if (buttons.size() > renderMax) {
                        renderIndex += 1;
                    }
                })
                .bounds(20, height - 20, width / 3, 20)
                .tooltip(Tooltip.create(Component.literal("exit")))
                .build();
        back = Button.builder(Component.literal("exit"), button -> {
                    this.onClose();
                    this.removed();
                })
                .bounds(20, height - 20, width / 3, 20)
                .tooltip(Tooltip.create(Component.literal("exit")))
                .build();*/
        /*no_fog_button = Button.builder(Component.literal("no_fog: " + ClientConfig.NO_FOG_ENABLED.get()), button -> {
                    ClientConfig.NO_FOG_ENABLED.set(!ClientConfig.NO_FOG_ENABLED.get());
                    no_fog_button.setTooltip(Tooltip.create(Component.literal("no_fog: " + ClientConfig.NO_FOG_ENABLED.get())));
                    no_fog_button.setMessage(Component.literal("no_fog: " + ClientConfig.NO_FOG_ENABLED.get()));
                })
                .bounds(width / 2 - 205, height / 2 + 20, 200, 20)
                .tooltip(Tooltip.create(Component.literal("no_fog: " + ClientConfig.NO_FOG_ENABLED.get())))
                .build();
        full_bright_button = Button.builder(Component.literal("full_bright: " + ClientConfig.FULL_BRIGHT_ENABLED.get()), button -> {
                    ClientConfig.FULL_BRIGHT_ENABLED.set(!ClientConfig.FULL_BRIGHT_ENABLED.get());
                    full_bright_button.setTooltip(Tooltip.create(Component.literal("full_bright: " + ClientConfig.FULL_BRIGHT_ENABLED.get())));
                    full_bright_button.setMessage(Component.literal("full_bright: " + ClientConfig.FULL_BRIGHT_ENABLED.get()));
                })
                .bounds(width / 2 + 5, height / 2 + 20, 200, 20)
                .tooltip(Tooltip.create(Component.literal("full_bright: " + ClientConfig.FULL_BRIGHT_ENABLED.get())))
                .build();
        release_mouse_button = Button.builder(Component.literal("release_mouse: " + ClientConfig.RELEASE_MOUSE_ENABLED.get()), button -> {
                    ClientConfig.RELEASE_MOUSE_ENABLED.set(!ClientConfig.RELEASE_MOUSE_ENABLED.get());
                    release_mouse_button.setTooltip(Tooltip.create(Component.literal("release_mouse: " + ClientConfig.RELEASE_MOUSE_ENABLED.get())));
                    release_mouse_button.setMessage(Component.literal("release_mouse: " + ClientConfig.RELEASE_MOUSE_ENABLED.get()));
                })
                .bounds(width / 2 - 205, height / 2 - 10, 200, 20)
                .tooltip(Tooltip.create(Component.literal("release_mouse: " + ClientConfig.RELEASE_MOUSE_ENABLED.get())))
                .build();*/

        /*addRenderableWidget(no_fog_button);
        addRenderableWidget(full_bright_button);
        addRenderableWidget(release_mouse_button);*/
        addRenderableWidget(exit);
        addRenderableWidget(openConfig);
        for (Button button : buttons) {
            addRenderableWidget(button);
        }

        /*Config.CONFIG.getValues().valueMap();
        Config.CONFIG.getSpec().valueMap();
        ClientConfig.CONFIG.getValues().valueMap();
        ClientConfig.CONFIG.getSpec().valueMap();*/
    }
    @Override
    public void render(GuiGraphics guiGraphics, int mouseX, int mouseY, float partialTick) {
        /*no_fog_button.render(guiGraphics, mouseX, mouseY, partialTick);
        full_bright_button.render(guiGraphics, mouseX, mouseY, partialTick);
        release_mouse_button.render(guiGraphics, mouseX, mouseY, partialTick);*/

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

