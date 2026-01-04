package org.infpancakefactory.ccb.tweaks.mixin;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Camera;
//? >= 1.21.2
//import net.minecraft.client.renderer.FogParameters;
import net.minecraft.client.renderer.FogRenderer;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;
import org.infpancakefactory.ccb.tweaks.config.ClientConfig;
import org.joml.Vector4f;
import org.spongepowered.asm.mixin.Mixin;

@Mixin(FogRenderer.class)
public class MixinFogRenderer_NoFog {
    @WrapMethod(method = {"setupFog"})
    //? < 1.21.2
    private static void noFog(Camera camera, FogRenderer.FogMode fogMode, float farPlaneDistance, boolean shouldCreateFog, float partialTick, Operation<Void> original) {
    //? >= 1.21.2
    //private static FogParameters noFog(Camera p_234173_, FogRenderer.FogMode p_234174_, Vector4f p_365467_, float p_234175_, boolean p_234176_, float p_234177_, Operation<FogParameters> original) {
        if (ClientConfig.NO_FOG_ENABLED.get()) {
            //? < 1.21.2
            RenderSystem.setShaderFogStart(Float.MAX_VALUE);
            //? >= 1.21.2
            //RenderSystem.setShaderFog(FogParameters.NO_FOG);
        } else {
            //? < 1.21.2
            original.call(camera, fogMode, farPlaneDistance, shouldCreateFog, partialTick);
            //? >= 1.21.2
            //original.call(p_234173_, p_234174_, p_365467_, p_234175_, p_234176_, p_234177_);
        }
        //? >= 1.21.2
        //return FogParameters.NO_FOG;
    }
    @Mixin(FogRenderer.DarknessFogFunction.class)
    public static class NoDarknessFog {
        @WrapMethod(method = {"setupFog"})
        private void noFog(FogRenderer.FogData p_234194_, LivingEntity p_234195_, MobEffectInstance p_234196_, float p_234197_, float p_234198_, Operation<Void> original) {
            if (ClientConfig.NO_FOG_ENABLED.get()) {
                //? < 1.21.2
                RenderSystem.setShaderFogStart(Float.MAX_VALUE);
                //? >= 1.21.2
                //RenderSystem.setShaderFog(FogParameters.NO_FOG);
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
                //? < 1.21.2
                RenderSystem.setShaderFogStart(Float.MAX_VALUE);
                //? >= 1.21.2
                //RenderSystem.setShaderFog(FogParameters.NO_FOG);
            } else {
                original.call(p_234194_, p_234195_, p_234196_, p_234197_, p_234198_);
            }
        }
    }
}
