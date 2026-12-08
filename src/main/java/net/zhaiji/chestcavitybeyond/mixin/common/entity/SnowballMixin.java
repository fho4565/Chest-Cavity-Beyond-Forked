package net.zhaiji.chestcavitybeyond.mixin.common.entity;

import com.llamalad7.mixinextras.sugar.Local;
import net.minecraft.world.entity.projectile.throwableitemprojectile.Snowball;
import net.minecraft.world.phys.EntityHitResult;
import net.zhaiji.chestcavitybeyond.util.MixinUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.ModifyVariable;

@Mixin(Snowball.class)
public abstract class SnowballMixin {
    /**
     * 根据水过敏属性设置伤害
     */
    @ModifyVariable(
        method = "onHitEntity(Lnet/minecraft/world/phys/EntityHitResult;)V",
        at = @At("STORE")
    )
    public int chestCavityBeyond$onHitEntity(int i, @Local(argsOnly = true) EntityHitResult result) {
        return MixinUtil.getSnowballDamage(result);
    }
}
