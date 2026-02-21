/*
package org.infpancakefactory.ccb.tweaks.mixin.feature.oldbabymob;

import com.llamalad7.mixinextras.injector.wrapmethod.WrapMethod;
import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import net.minecraft.client.model.BabyModelTransform;
import net.minecraft.client.model.animal.cow.BabyCowModel;
import net.minecraft.client.model.animal.cow.CowModel;
import net.minecraft.client.model.geom.PartPose;
import net.minecraft.client.model.geom.builders.*;
import org.infpancakefactory.ccb.tweaks.config.ClientConfig;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;

import java.util.Set;

import static org.infpancakefactory.ccb.tweaks.mixin.feature.oldbabymob.MixinCowModel.BABY_TRANSFORMER;

@Mixin(BabyCowModel.class)
public class MixinBabyCowModel {

    @WrapMethod(method = "createBodyLayer")
    private static LayerDefinition ccbTweaks$createBodyLayer(Operation<LayerDefinition> original) {
        if (ClientConfig.OLD_BABY_COW.get()) {
            return CowModel.createBodyLayer().apply(BABY_TRANSFORMER);
        } else return original.call();
    }

}
*/
