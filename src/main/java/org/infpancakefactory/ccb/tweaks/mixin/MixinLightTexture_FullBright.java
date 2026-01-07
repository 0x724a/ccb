package org.infpancakefactory.ccb.tweaks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
import net.minecraft.client.renderer.LightTexture;
import net.minecraft.network.chat.Component;
import org.infpancakefactory.ccb.tweaks.config.ClientConfig;
import org.infpancakefactory.ccb.tweaks.config.Config;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

import java.lang.annotation.Annotation;

import static net.minecraft.client.Options.genericValueLabel;

@Mixin(LightTexture.class)
public class MixinLightTexture_FullBright {
    @Unique
    private static final OptionInstance<Double> ccbTweaks$lightOption = new OptionInstance<>("options.gamma", OptionInstance.noTooltip(), (p_231913_, p_231914_) -> genericValueLabel(p_231913_, (int)(15 * (double)100.0F)), OptionInstance.UnitDouble.INSTANCE, (double)15F, (p_325913_) -> {});
    @WrapOperation(method = "updateLightTexture", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Options;gamma()Lnet/minecraft/client/OptionInstance;"))
    private OptionInstance<Double> full(Options instance, Operation<OptionInstance<Double>> original) {
        if (ClientConfig.FULL_BRIGHT_ENABLED.get()){
            return ccbTweaks$lightOption;
        }
        return original.call(instance);
    }
}
