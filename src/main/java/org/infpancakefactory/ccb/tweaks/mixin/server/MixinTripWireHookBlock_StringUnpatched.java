package org.infpancakefactory.ccb.tweaks.mixin.server;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import net.minecraft.world.level.block.TripWireHookBlock;
import org.infpancakefactory.ccb.tweaks.statics.config.Config;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(TripWireHookBlock.class)
public class MixinTripWireHookBlock_StringUnpatched {
    //? if < 1.21.2 && (neoforge || legacyforge) {
    @ModifyExpressionValue(method = "calculateState", at = @At(value = "INVOKE", target = "Lnet/minecraft/world/level/block/state/BlockState;isAir()Z"))
    private static boolean ccbTweaks$C(boolean original) {
        if (Config.VANILLA_STRING_TRIPWIRE_HOOK_ENABLED.get()) {
            return false;
        } else {
            return original;
        }
    }
    //? }
}


