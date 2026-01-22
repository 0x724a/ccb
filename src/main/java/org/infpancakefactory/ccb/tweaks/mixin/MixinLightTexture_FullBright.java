package org.infpancakefactory.ccb.tweaks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import net.minecraft.client.OptionInstance;
import net.minecraft.client.Options;
//? < 26.1
import net.minecraft.client.renderer.LightTexture;
//? >= 26.1
//import net.minecraft.client.renderer.Lightmap;
//? 1.21.11
//import static net.minecraft.client.Options.genericValueLabel;

import org.infpancakefactory.ccb.tweaks.config.ClientConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

//? <26.1 {
@Mixin(LightTexture.class)
public class MixinLightTexture_FullBright {
    @Unique
    private static final OptionInstance<Double> ccbTweaks$lightOption = new OptionInstance<>("options.gamma", OptionInstance.noTooltip(), (p_231913_, p_231914_) -> Options.genericValueLabel(p_231913_, (int)(15 * (double)100.0F)), OptionInstance.UnitDouble.INSTANCE, (double)15F, (p_325913_) -> {});
    @WrapOperation(method = "updateLightTexture", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Options;gamma()Lnet/minecraft/client/OptionInstance;"))
    private OptionInstance<Double> full(Options instance, Operation<OptionInstance<Double>> original) {
        if (ClientConfig.FULL_BRIGHT_ENABLED.get()){
            return ccbTweaks$lightOption;
        }
        return original.call(instance);
    }
}
//? } elif >=1.21.1 {
/*@Mixin(Lightmap.class)
public class MixinLightTexture_FullBright {
    @WrapOperation(method = "getBrightness", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/Mth;lerp(FFF)F"))
    private static float full(float delta, float start, float end, Operation<Float> original) {
        if (ClientConfig.FULL_BRIGHT_ENABLED.get()){
            return 15;
        }
        return original.call(delta, start, end);
    }
}
*///? }