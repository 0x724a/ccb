package org.infpancakefactory.ccb.tweaks.client.gui.simple;

import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.network.chat.Component;
import org.infpancakefactory.ccb.tweaks.compat.minecraft.GuiGraphicsIn;
import org.infpancakefactory.ccb.tweaks.compat.neoforge.ConfigValueIn;
import org.infpancakefactory.ccb.tweaks.client.gui.simple.inputstruct.InputStruct;
import org.infpancakefactory.ccb.tweaks.client.gui.simple.widget.CustomButton;
import org.infpancakefactory.ccb.tweaks.client.gui.simple.widget.CustomEditBox;
import org.infpancakefactory.ccb.tweaks.client.gui.simple.widget.CustomOptionDisplay;
import org.infpancakefactory.ccb.tweaks.client.gui.simple.widget.OptionSetterDisplay;

import java.util.ArrayList;
import java.util.function.Supplier;
import java.util.regex.Pattern;

public class SimpleScreen extends AbstractSimpleScreen {

    public SimpleScreen(Component title, Screen last) {
        super(title);
        this.last = last;
    }

    ArrayList<InputStruct> list = new ArrayList<>();

    Screen last;

    ArrayList<CustomOptionDisplay> customOptionDisplays = new ArrayList<>();

    CustomButton exit;
    CustomEditBox edit;

    OptionSetterDisplay setterDisplay;

    Pattern pattern;

    public void add(InputStruct struct) {
        list.add(struct);
    }

    public int getUnit() {
        return (this.width / 64);
    }

    public int getUnitX(int i) {
        return i * (this.width / 64);
    }

    public int getUnitY(int i) {
        return i * (this.height / 64);
    }



    @Override
    protected void init() {

        customOptionDisplays.clear();

        String[] tmpTag = {"null"};

        setterDisplay = OptionSetterDisplay.create(
                InputStruct.of("null", "null",
                        Component
                                .translatable("tweaks.ccb.org.infpancakefactory.settings.null"),
                        Component
                                .translatable("tweaks.ccb.org.infpancakefactory.settings.null.tooltip"),
                        tmpTag, (UpdateLogic<Object, ConfigValueIn>) (input, o) -> {
                            o.get().set(input);
                            o.get().save();
                        }
                ), x -> {}
        );

        exit = CustomButton.of(Component.nullToEmpty("x"),
                x -> { onClose(); removed(); } );

        edit = CustomEditBox.of(Minecraft.getInstance().font,
                Component.nullToEmpty("🔍 Search for anything."));

        for (var i : list) {
            var c = CustomOptionDisplay.create(
                    i, x -> setterDisplay
                            .setStruct(x.getStruct())
            );
            addRenderableWidget(c);
            customOptionDisplays.add(c);
        }

        pattern = Pattern.compile(
                ".*" + Pattern.quote(edit.getValue()) + ".*",
                Pattern.CASE_INSENSITIVE
        );

        addRenderableWidget(exit);
        addRenderableWidget(edit);
        addRenderableWidget(setterDisplay);
    }

    @Override
    public void ccbtweaks$render(GuiGraphicsIn guiGraphics, int mouseX, int mouseY, float partialTick) {
        this.renderTransparentBackground(guiGraphics.getGraphics());

        {
            pattern = Pattern.compile(
                    ".*" + Pattern.quote(edit.getValue()) + ".*",
                    Pattern.CASE_INSENSITIVE
            );
        }



        exit.setXYWH(
                getUnitX(1), getUnitY(1),
                getUnitY(4), getUnitY(4)
        );

        edit.setXYWH(
                getUnitX(2) + getUnitY(4),getUnitY(1),
                getUnitX(16), getUnitY(4)
        );

        setterDisplay.setXYWH(
                getUnitX(36), getUnitY(4),
                getUnitX(26), getUnitY(56)
        );

        int now = 0;
        for (CustomOptionDisplay c : customOptionDisplays) {

            c.setWidth(getUnitX(24));
            c.setHeight(getUnitY(6));

            c.setX(now * getUnitX(1) + getUnitX(4));
            c.setY(now * getUnitY(7) + getUnitY(16));

            c.render(guiGraphics.getGraphics(), mouseX, mouseY, partialTick);

            now++;
        }

        exit.render(guiGraphics.getGraphics(), mouseX, mouseY, partialTick);
        edit.render(guiGraphics.getGraphics(), mouseX, mouseY, partialTick);
        setterDisplay.render(guiGraphics.getGraphics(), mouseX, mouseY, partialTick);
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
    public void onClose() {
        Minecraft.getInstance().setScreen(last);
    }

}
