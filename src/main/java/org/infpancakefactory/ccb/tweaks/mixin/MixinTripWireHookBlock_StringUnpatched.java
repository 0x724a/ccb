package org.infpancakefactory.ccb.tweaks.mixin;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
//? legacyforge {
/*
import net.minecraftforge.fml.loading.progress.ProgressMeter;
import net.minecraftforge.fml.loading.progress.StartupNotificationManager;*/
//?} else neoforge {
/*import net.minecraft.world.level.block.TripWireHookBlock;
import net.neoforged.fml.loading.progress.ProgressMeter;
import net.neoforged.fml.loading.progress.StartupNotificationManager;
import org.infpancakefactory.ccb.tweaks.config.Config;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
@Mixin(TripWireHookBlock.class)
public class MixinTripWireHookBlock_StringUnpatched {
    @ModifyExpressionValue(method = "calculateState", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;isAir()Z"))
    private static boolean C(boolean original) {
        if (Config.VANILLA_STRING_TRIPWIRE_HOOK_ENABLED.get()) {
            return false;
        } else {
            return original;
        }
    }
}
*///?}


