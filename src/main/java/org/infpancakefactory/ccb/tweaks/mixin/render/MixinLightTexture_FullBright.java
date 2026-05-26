package org.infpancakefactory.ccb.tweaks.mixin.render;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;

//? < 26.1 {
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.mojang.blaze3d.platform.NativeImage;
import net.minecraft.client.Minecraft;
import net.minecraft.client.Options;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LightTexture;
//? >1.20
import net.minecraft.client.OptionInstance;
//? } else {
/*import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.player.LocalPlayer;
import net.minecraft.client.Camera;
import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.EndFlashState;
import net.minecraft.client.renderer.GameRenderer;
import net.minecraft.client.renderer.LightmapRenderStateExtractor;
import net.minecraft.client.renderer.state.LightmapRenderState;
import net.minecraft.world.attribute.EnvironmentAttributes;
import net.minecraft.util.ARGB;
import net.minecraft.util.profiling.Profiler;
import net.minecraft.util.profiling.ProfilerFiller;
*///? }
//? < 1.20 {
/*import net.minecraft.client.renderer.texture.DynamicTexture;
import com.mojang.math.Vector3f;
import net.minecraft.world.level.Level;
*///? }

import net.minecraft.world.effect.MobEffects;
import org.infpancakefactory.ccb.tweaks.statics.config.ClientConfig;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;

//? <26.1 {
@Mixin(LightTexture.class)
public abstract class MixinLightTexture_FullBright {
    //? >= 1.20.1 {
    @Unique
    private static final OptionInstance<Double> ccbTweaks$lightOption = new OptionInstance<>("options.gamma", OptionInstance.noTooltip(), (p_231913_, p_231914_) -> Options.genericValueLabel(p_231913_, (int)(15 * (double)100.0F)), OptionInstance.UnitDouble.INSTANCE, (double)15F, (p_325913_) -> {});
    @WrapOperation(method = "updateLightTexture", at = @At(value = "INVOKE", target = "Lnet/minecraft/client/Options;gamma()Lnet/minecraft/client/OptionInstance;"))
    private OptionInstance<Double> ccbTweaks$full(Options instance, Operation<OptionInstance<Double>> original) {
        if (ClientConfig.FULL_BRIGHT_ENABLED.get()){
            return ccbTweaks$lightOption;
        }
        return original.call(instance);
    }
    //? } else {
    /*@Shadow private boolean updateLightTexture;
    @Shadow @Final private Minecraft minecraft;
    @Shadow private float blockLightRedFlicker;
    @Shadow protected abstract float getBrightness(Level par1, int par2);
    @Shadow @Final private GameRenderer renderer;
    @Shadow protected abstract float notGamma(float par1);
    @Shadow @Final private NativeImage lightPixels;
    @Shadow @Final private DynamicTexture lightTexture;

    @WrapMethod(method = "updateLightTexture")
    public void ccbTweaks$updateLightTexture(float partialTicks, Operation<Void> original) {
        if (this.updateLightTexture) {
            this.updateLightTexture = false;
            this.minecraft.getProfiler().push("lightTex");
            ClientLevel clientLevel = this.minecraft.level;
            if (clientLevel != null) {
                float f = clientLevel.getSkyDarken(1.0F);
                float g;
                if (clientLevel.getSkyFlashTime() > 0) {
                    g = 1.0F;
                } else {
                    g = f * 0.95F + 0.05F;
                }

                float h = this.minecraft.player.getWaterVision();
                float i;
                if (this.minecraft.player.hasEffect(MobEffects.NIGHT_VISION)) {
                    i = GameRenderer.getNightVisionScale(this.minecraft.player, partialTicks);
                } else if (h > 0.0F && this.minecraft.player.hasEffect(MobEffects.CONDUIT_POWER)) {
                    i = h;
                } else {
                    i = 0.0F;
                }

                Vector3f vector3f = new Vector3f(f, f, 1.0F);
                vector3f.lerp(new Vector3f(1.0F, 1.0F, 1.0F), 0.35F);
                float j = this.blockLightRedFlicker + 1.5F;
                Vector3f vector3f2 = new Vector3f();

                for(int k = 0; k < 16; ++k) {
                    for(int l = 0; l < 16; ++l) {
                        float m = this.getBrightness(clientLevel, k) * g;
                        float n = this.getBrightness(clientLevel, l) * j;
                        float p = n * ((n * 0.6F + 0.4F) * 0.6F + 0.4F);
                        float q = n * (n * n * 0.6F + 0.4F);
                        vector3f2.set(n, p, q);
                        if (clientLevel.effects().forceBrightLightmap()) {
                            vector3f2.lerp(new Vector3f(0.99F, 1.12F, 1.0F), 0.25F);
                        } else {
                            Vector3f vector3f3 = vector3f.copy();
                            vector3f3.mul(m);
                            vector3f2.add(vector3f3);
                            vector3f2.lerp(new Vector3f(0.75F, 0.75F, 0.75F), 0.04F);
                            if (this.renderer.getDarkenWorldAmount(partialTicks) > 0.0F) {
                                float r = this.renderer.getDarkenWorldAmount(partialTicks);
                                Vector3f vector3f4 = vector3f2.copy();
                                vector3f4.mul(0.7F, 0.6F, 0.6F);
                                vector3f2.lerp(vector3f4, r);
                            }
                        }

                        vector3f2.clamp(0.0F, 1.0F);
                        if (i > 0.0F) {
                            float s = Math.max(vector3f2.x(), Math.max(vector3f2.y(), vector3f2.z()));
                            if (s < 1.0F) {
                                float r = 1.0F / s;
                                Vector3f vector3f4 = vector3f2.copy();
                                vector3f4.mul(r);
                                vector3f2.lerp(vector3f4, i);
                            }
                        }

                        float s = 15;
                        Vector3f vector3f5 = vector3f2.copy();
                        vector3f5.map(this::notGamma);
                        vector3f2.lerp(vector3f5, s);
                        vector3f2.lerp(new Vector3f(0.75F, 0.75F, 0.75F), 0.04F);
                        vector3f2.clamp(0.0F, 1.0F);
                        vector3f2.mul(255.0F);
                        int u = (int)vector3f2.x();
                        int v = (int)vector3f2.y();
                        int w = (int)vector3f2.z();
                        this.lightPixels.setPixelRGBA(l, k, -16777216 | w << 16 | v << 8 | u);
                    }
                }

                this.lightTexture.upload();
                this.minecraft.getProfiler().pop();
            }
        }
    }
    *///? }
}
//? } else {
/*@Mixin(LightmapRenderStateExtractor.class)
public abstract class MixinLightTexture_FullBright {
    @Shadow private boolean needsUpdate;
    @Shadow @Final private Minecraft minecraft;
    @Shadow @Final private GameRenderer renderer;
    @Shadow private float blockLightFlicker;

    @WrapMethod(method = "extract")
    private void ccbTweaks$full(LightmapRenderState renderState, float partialTicks, Operation<Void> original) {
        if (ClientConfig.FULL_BRIGHT_ENABLED.get()){
            renderState.needsUpdate = this.needsUpdate;
            if (this.needsUpdate) {
                ClientLevel level = this.minecraft.level;
                LocalPlayer player = this.minecraft.player;
                if (level != null && player != null) {
                    ProfilerFiller profiler = Profiler.get();
                    profiler.push("lightmapExtract");
                    Camera camera = this.renderer.getMainCamera();
                    renderState.blockFactor = this.blockLightFlicker + 1.4F;
                    renderState.blockLightTint = ARGB.vector3fFromRGB24(camera.attributeProbe().getValue(EnvironmentAttributes.BLOCK_LIGHT_TINT, partialTicks));
                    renderState.skyFactor = camera.attributeProbe().getValue(EnvironmentAttributes.SKY_LIGHT_FACTOR, partialTicks);
                    renderState.skyLightColor = ARGB.vector3fFromRGB24(camera.attributeProbe().getValue(EnvironmentAttributes.SKY_LIGHT_COLOR, partialTicks));
                    EndFlashState endFlashState = level.endFlashState();
                    if (endFlashState != null && !this.minecraft.options.hideLightningFlash().get()) {
                        float intensity = endFlashState.getIntensity(partialTicks);
                        if (this.minecraft.gui.getBossOverlay().shouldCreateWorldFog()) {
                            renderState.skyFactor += intensity / 3.0F;
                        } else {
                            renderState.skyFactor += intensity;
                        }
                    }

                    renderState.ambientColor = ARGB.vector3fFromRGB24(camera.attributeProbe().getValue(EnvironmentAttributes.AMBIENT_LIGHT_COLOR, partialTicks));
                    renderState.brightness = 15;
                    renderState.darknessEffectScale = 0;
                    if (player.hasEffect(MobEffects.NIGHT_VISION)) {
                        renderState.nightVisionEffectIntensity = GameRenderer.getNightVisionScale(player, partialTicks);
                    } else {
                        renderState.nightVisionEffectIntensity = 0.0F;
                    }

                    renderState.nightVisionColor = ARGB.vector3fFromRGB24(camera.attributeProbe().getValue(EnvironmentAttributes.NIGHT_VISION_COLOR, partialTicks));
                    renderState.bossOverlayWorldDarkening = 0;
                    profiler.pop();
                    this.needsUpdate = false;
                }
            }
        }
        original.call(renderState, partialTicks);
    }
}
*///? }