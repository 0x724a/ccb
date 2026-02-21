/*
package org.infpancakefactory.ccb.tweaks.mixin.feature.oldbabymob;

import com.mojang.serialization.Codec;
import com.mojang.serialization.codecs.RecordCodecBuilder;
import net.minecraft.client.renderer.entity.CowRenderer;
import net.minecraft.core.ClientAsset;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.animal.cow.CowVariant;
import net.minecraft.world.entity.variant.ModelAndTexture;
import net.minecraft.world.entity.variant.SpawnPrioritySelectors;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;

@Mixin(CowVariant.class)
public abstract class MixinCowVariant {
    @Shadow
    @Final
    @Mutable
    public static Codec<CowVariant> DIRECT_CODEC;
    @Shadow
    @Final
    @Mutable
    public static Codec<CowVariant> NETWORK_CODEC;
    @Shadow
    @Final
    private ModelAndTexture<CowVariant.ModelType> modelAndTexture;

    @Shadow
    public abstract ModelAndTexture<CowVariant.ModelType> modelAndTexture();

    @Shadow
    @Final
    private ClientAsset.ResourceTexture babyTexture;

    {
         babyTexture = modelAndTexture.asset();
    }
}
*/
