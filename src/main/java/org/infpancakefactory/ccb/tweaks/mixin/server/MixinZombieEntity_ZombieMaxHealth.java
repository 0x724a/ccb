package org.infpancakefactory.ccb.tweaks.mixin.server;

//? < 1.21.11
import net.minecraft.world.entity.monster.Zombie;
//? >= 1.21.11
//import net.minecraft.world.entity.monster.zombie.Zombie;
        import org.spongepowered.asm.mixin.Mixin;

@Mixin(Zombie.class)
public class MixinZombieEntity_ZombieMaxHealth {
    // neoforge 21.1.205 fix, 21.1.218 unfix.
    /*@WrapOperation(require = 0,method = {"handleAttributes"}, at = @At(value = "INVOKE", target = "Lnet/minecraft/world/entity/monster/Zombie;setHealth(F)V"))
    private void ccbTweaks$handleArrt(Zombie instance, float v, Operation<Void> original) {
        if (!Config.VANILLA_ZOMBIE_MAX_HEALTH_ENABLED.get()) {
            original.call(instance, v);
        }
    }*/
}
