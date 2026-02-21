package org.infpancakefactory.ccb.tweaks.mixin.resource;

import com.google.gson.JsonObject;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.renderer.block.model.BlockElement;
import net.minecraft.util.GsonHelper;
import org.infpancakefactory.ccb.tweaks.config.ClientConfig;
import org.infpancakefactory.ccb.tweaks.mixin.EmptyMixinTarget;
import org.spongepowered.asm.mixin.Mixin;

//? <1.21.9
@Mixin(BlockElement.Deserializer.class)
//? >= 1.21.9
//@Mixin(EmptyMixinTarget.class)
public class MixinBlockElement_AnyRotation {
    //? < 1.21.9 {
    @WrapMethod(method = "getAngle")
    public float ccbTweaks$getAngle(JsonObject json, Operation<Float> original) {
        if (ClientConfig.UNLOCK_MODEL_ROTATION.get()) {
            return GsonHelper.getAsFloat(json, "angle");
        } else return original.call(json);
    }
    //? }
}
