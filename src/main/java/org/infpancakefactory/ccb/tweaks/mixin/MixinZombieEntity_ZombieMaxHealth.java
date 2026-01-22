package org.infpancakefactory.ccb.tweaks.mixin;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
//? < 1.21.11
import net.minecraft.world.entity.monster.Zombie;
//? >= 1.21.11
//import net.minecraft.world.entity.monster.zombie.Zombie;
import org.infpancakefactory.ccb.tweaks.config.Config;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

@Mixin(Zombie.class)
public class MixinZombieEntity_ZombieMaxHealth {
    // neoforge 21.1.205 fix, 21.1.218 unfix.
    /*@WrapOperation(require = 0,method = {"handleAttributes"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/monster/Zombie;setHealth(F)V"))
    private void handleArrt(Zombie instance, float v, Operation<Void> original) {
        if (!Config.VANILLA_ZOMBIE_MAX_HEALTH_ENABLED.get()) {
            original.call(instance, v);
        }
    }*/
}
