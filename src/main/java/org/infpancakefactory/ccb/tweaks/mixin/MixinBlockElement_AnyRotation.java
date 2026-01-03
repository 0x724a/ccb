package org.infpancakefactory.ccb.tweaks.mixin;

import com.google.gson.JsonObject;
import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.renderer.block.model.BlockElement;
import net.minecraft.util.GsonHelper;
import org.infpancakefactory.ccb.tweaks.config.ClientConfig;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.gen.Accessor;
import org.spongepowered.asm.mixin.gen.Invoker;

@Mixin(BlockElement.Deserializer.class)
public class MixinBlockElement_AnyRotation {
    //? < 1.21.11 {
    @WrapMethod(method = "getAngle")
    public float getAngle(JsonObject json, Operation<Float> original) {
        if (ClientConfig.UNLOCK_MODEL_ROTATION.get() || ClientConfig.ALLOW_SQUAREFUL_HELPER_USES.get()) {
            return GsonHelper.getAsFloat(json, "angle");
        } else return original.call(json);
    }
    //? }
}
