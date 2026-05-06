package org.infpancakefactory.ccb.tweaks.mixin.render;


//? >= 1.21.11 {
/*import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.client.renderer.fog.environment.*;
import com.mojang.blaze3d.buffers.GpuBuffer;
*///? } else
import com.mojang.blaze3d.shaders.FogShape;
import net.minecraft.client.renderer.FogRenderer;

//? >= 1.21.2 && <1.21.11
//import net.minecraft.client.renderer.FogParameters;
//? < 1.21.11
//? >= 1.20.1
//import org.joml.Vector4f;

import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.entity.LivingEntity;

import org.infpancakefactory.ccb.tweaks.CommonEntrypoint;
import org.infpancakefactory.ccb.tweaks.statics.config.ClientConfig;

import org.spongepowered.asm.mixin.Mixin;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.mojang.blaze3d.systems.RenderSystem;
import net.minecraft.client.Camera;

@Mixin(FogRenderer.class)
public class MixinFogRenderer_NoFog {
    //? >= 1.21.11 {
    /*@Shadow
    private static final List<FogEnvironment> FOG_ENVIRONMENTS = Lists.newArrayList(
            new LavaFogEnvironment(),
            new PowderedSnowFogEnvironment(),
            new BlindnessFogEnvironment(),
            new DarknessFogEnvironment(),
            new WaterFogEnvironment(),
            new AtmosphericFogEnvironment()
    );

    @Shadow private static boolean fogEnabled = true;
    *///? }
    @WrapMethod(method = {"setupFog"})
    //? <1.20.1
    private static void ccbTweaks$noFog(Camera activeRenderInfo, FogRenderer.FogMode fogType, float farPlaneDistance, boolean nearFog, Operation<Void> original) {
    //? >= 1.20.1 && <1.21.2
    //private static void ccbTweaks$noFog(Camera camera, FogRenderer.FogMode fogMode, float farPlaneDistance, boolean shouldCreateFog, float partialTick, Operation<Void> original) {
    //? >= 1.21.2 && < 1.21.11
    //private static FogParameters ccbTweaks$noFog(Camera camera, FogRenderer.FogMode fogMode, Vector4f fogColor, float renderDistance, boolean isFoggy, float partialTick, Operation<FogParameters> original) {
    //? >= 1.21.11
    //private Vector4f ccbTweaks$noFog(Camera camera, int renderDistanceInChunks, DeltaTracker deltaTracker, float darkenWorldAmount, ClientLevel level, Operation<Vector4f> original) {
        if (ClientConfig.NO_FOG_ENABLED.get()) {
            //? < 1.21.2
            RenderSystem.setShaderFogStart(Float.MAX_VALUE);
            RenderSystem.setShaderFogEnd(Float.MAX_VALUE);
            RenderSystem.setShaderFogShape(FogShape.CYLINDER);
            //? >= 1.21.2 && < 1.21.11
            //RenderSystem.setShaderFog(FogParameters.NO_FOG);
            //? >= 1.21.11 {
            /*fogEnabled = false;
            return original.call(camera, renderDistanceInChunks, deltaTracker, darkenWorldAmount, level);
            *///? }

        } else {
            //? <1.20.1
            original.call(activeRenderInfo, fogType, farPlaneDistance, nearFog);
            //? >= 1.20.1 && < 1.21.2
            //original.call(camera, fogMode, farPlaneDistance, shouldCreateFog, partialTick);
            //? >= 1.21.2 && < 1.21.11
            //original.call(camera, fogMode, fogColor, renderDistance, isFoggy, partialTick);
            //? >1.21.11 {
            /*fogEnabled = true;
            original.call(camera, renderDistanceInChunks, deltaTracker, darkenWorldAmount, level);
            *///? }
        }
        //? >= 1.21.2 && < 1.21.11
        //return FogParameters.NO_FOG;
        //? >= 1.21.11
        //return original.call(camera, renderDistanceInChunks, deltaTracker, darkenWorldAmount, level);
    }

    //? <1.21.11 && >=1.20
    //@Mixin(FogRenderer.DarknessFogFunction.class)
    //? >=1.21.11
    //@Mixin(DarknessFogEnvironment.class)
    //? <1.20
    @Mixin(CommonEntrypoint.class)
    public static class NoDarknessFog {
        //? >= 1.20.1 {
        /*@WrapMethod(method = {"setupFog"})
        //? <1.21.11
        private void noFog(FogRenderer.FogData p_234194_, LivingEntity p_234195_, MobEffectInstance p_234196_, float p_234197_, float p_234198_, Operation<Void> original) {
        //? >=1.21.11
        //private void ccbTweaks$noFog(FogData fog, Camera camera, ClientLevel level, float renderDistance, DeltaTracker deltaTracker, Operation<Void> original) {
            if (ClientConfig.NO_FOG_ENABLED.get()) {
                //? < 1.21.2
                RenderSystem.setShaderFogStart(Float.MAX_VALUE);
                RenderSystem.setShaderFogEnd(Float.MAX_VALUE);
                RenderSystem.setShaderFogShape(FogShape.CYLINDER);
                //? >= 1.21.2 && < 1.21.11
                //RenderSystem.setShaderFog(FogParameters.NO_FOG);
            } else {
                //? < 1.21.11
                original.call(p_234194_, p_234195_, p_234196_, p_234197_, p_234198_);
                //? >= 1.21.11
                //original.call(fog, camera, level, renderDistance, deltaTracker);
            }
        }
        *///? }
    }
    //? < 1.21.11 && >= 1.20
    //@Mixin(FogRenderer.BlindnessFogFunction.class)
    //? >= 1.21.11
    //@Mixin(BlindnessFogEnvironment.class)
    //? < 1.20
    @Mixin(CommonEntrypoint.class)
    public static class NoBlindnessFog {
        //? >= 1.20.1 {
        /*@WrapMethod(method = {"setupFog"})
        //? < 1.21.11
        private void ccbTweaks$noFog(FogRenderer.FogData p_234194_, LivingEntity p_234195_, MobEffectInstance p_234196_, float p_234197_, float p_234198_, Operation<Void> original) {
        //? >= 1.21.11
        //private void ccbTweaks$noFog(FogData fog, Camera camera, ClientLevel level, float renderDistance, DeltaTracker deltaTracker, Operation<Void> original) {
            if (ClientConfig.NO_FOG_ENABLED.get()) {
                //? < 1.21.2
                RenderSystem.setShaderFogStart(Float.MAX_VALUE);
                RenderSystem.setShaderFogEnd(Float.MAX_VALUE);
                RenderSystem.setShaderFogShape(FogShape.CYLINDER);
                //? >= 1.21.2 && < 1.21.11
                //RenderSystem.setShaderFog(FogParameters.NO_FOG);
            } else {
                //? < 1.21.11
                original.call(p_234194_, p_234195_, p_234196_, p_234197_, p_234198_);
                //? > 1.21.11
                //original.call(fog, camera, level, renderDistance, deltaTracker);
            }
        }
        *///? }
    }
    //? >= 1.21.11 {
    /*@Mixin(WaterFogEnvironment.class)
    public static class NoWaterFog {

    }
    *///? }
}
