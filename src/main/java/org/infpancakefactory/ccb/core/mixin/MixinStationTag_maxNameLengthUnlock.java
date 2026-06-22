package org.infpancakefactory.ccb.core.mixin;

import de.mrjulsen.crn.client.gui.windows.ScheduleBoardWindow;
import de.mrjulsen.crn.data.settings.StationTag;
import de.mrjulsen.mcdragonlib.client.gui.widgets.base.DLGuiComponent;
import de.mrjulsen.mcdragonlib.client.gui.widgets.components.DLEditableLabel;
import net.minecraft.client.gui.components.EditBox;
import org.spongepowered.asm.mixin.*;
import org.spongepowered.asm.mixin.injection.*;

@Pseudo
@Mixin({EditBox.class})
public class MixinStationTag_maxNameLengthUnlock {
    @ModifyVariable(method = "setMaxLength", at = @At(value = "HEAD"), argsOnly = true)
    public int a(int value) {
        if ((Object) this instanceof DLEditableLabel && value == StationTag.MAX_NAME_LENGTH) {
            return 1024;
        }
        return value;
    }
}
