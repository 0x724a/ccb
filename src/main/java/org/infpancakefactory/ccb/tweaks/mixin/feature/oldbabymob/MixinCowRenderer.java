/*
package org.infpancakefactory.ccb.tweaks.mixin.feature.oldbabymob;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import me.fallenbreath.conditionalmixin.api.annotation.Condition;
import me.fallenbreath.conditionalmixin.api.annotation.Restriction;
*/
/*import net.minecraft.client.renderer.entity.CowRenderer;
*//*
import net.minecraft.client.renderer.entity.state.CowRenderState;
import net.minecraft.client.renderer.texture.MissingTextureAtlasSprite;
import net.minecraft.resources.Identifier;
import org.infpancakefactory.ccb.tweaks.config.ClientConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;

@Restriction(
        require = @Condition(value = "minecraft", versionPredicates = {"[26.1, )"})
)
@Mixin(CowRenderer.class)
public class MixinCowRenderer {
    @WrapMethod(method = "Lnet/minecraft/client/renderer/entity/CowRenderer;getTextureLocation(Lnet/minecraft/client/renderer/entity/state/CowRenderState;)Lnet/minecraft/resources/Identifier;")
    private Identifier ccbTweaks$mixinTextureLocation(CowRenderState state, Operation<Identifier> original) {
        if (ClientConfig.OLD_BABY_COW.get()) {
            if (state.variant != null) {
                return state.variant.modelAndTexture().asset().texturePath();
            } else {
                return MissingTextureAtlasSprite.getLocation();
            }
        } else return original.call(state);
    }
}
*/
