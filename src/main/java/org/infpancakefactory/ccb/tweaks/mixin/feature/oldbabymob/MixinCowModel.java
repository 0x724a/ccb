/*
package org.infpancakefactory.ccb.tweaks.mixin.feature.oldbabymob;

import net.minecraft.client.model.BabyModelTransform;
import net.minecraft.client.model.animal.cow.CowModel;
import net.minecraft.client.model.geom.builders.MeshTransformer;
import org.infpancakefactory.ccb.tweaks.config.ClientConfig;
import org.spongepowered.asm.mixin.Final;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Mutable;
import org.spongepowered.asm.mixin.Shadow;

import java.util.Set;

@Mixin(CowModel.class)
public class MixinCowModel {
    @Shadow
    @Final
    @Mutable
    public static MeshTransformer BABY_TRANSFORMER;
    static {
        if (ClientConfig.OLD_BABY_COW.get())
            BABY_TRANSFORMER = new BabyModelTransform(false, 8.0F, 6.0F, Set.of("head"));
    }
}
*/
