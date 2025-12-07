package org.infpancakefactory.ccb.tweaks.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Camera;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import org.infpancakefactory.ccb.tweaks.config.ClientConfig;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(FogRenderer.class)
public class MixinFogRenderer_NoFog {
    @WrapMethod(method = {"setupFog"})
    private static void noFog(Camera camera, FogRenderer.FogMode fogMode, float farPlaneDistance, boolean shouldCreateFog, float partialTick, Operation<Void> original) {
        if (ClientConfig.NO_FOG_ENABLED.get()) {
            RenderSystem.setShaderFogStart(Float.MAX_VALUE);
        } else {
            original.call(camera, fogMode, farPlaneDistance, shouldCreateFog, partialTick);
        }
    }
    @Mixin(FogRenderer.DarknessFogFunction.class)
    public static class NoDarknessFog {
        @WrapMethod(method = {"setupFog"})
        private void noFog(FogRenderer.FogData p_234194_, LivingEntity p_234195_, MobEffectInstance p_234196_, float p_234197_, float p_234198_, Operation<Void> original) {
            if (ClientConfig.NO_FOG_ENABLED.get()) {
                RenderSystem.setShaderFogStart(Float.MAX_VALUE);
            } else {
                original.call(p_234194_, p_234195_, p_234196_, p_234197_, p_234198_);
            }
        }
    }
    @Mixin(FogRenderer.BlindnessFogFunction.class)
    public static class NoBlindnessFog {
        @WrapMethod(method = {"setupFog"})
        private void noFog(FogRenderer.FogData p_234194_, LivingEntity p_234195_, MobEffectInstance p_234196_, float p_234197_, float p_234198_, Operation<Void> original) {
            if (ClientConfig.NO_FOG_ENABLED.get()) {
                RenderSystem.setShaderFogStart(Float.MAX_VALUE);
            } else {
                original.call(p_234194_, p_234195_, p_234196_, p_234197_, p_234198_);
            }
        }
    }
}
