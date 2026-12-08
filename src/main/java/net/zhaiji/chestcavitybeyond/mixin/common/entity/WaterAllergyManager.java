package net.zhaiji.chestcavitybeyond.mixin.common.entity;

import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.animal.golem.SnowGolem;
import net.minecraft.world.entity.monster.Blaze;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.monster.Strider;
import net.zhaiji.chestcavitybeyond.util.OrganAttributeUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(
        value = {
                LivingEntity.class,
                Blaze.class,
                EnderMan.class,
                SnowGolem.class,
                Strider.class
        }
)
public abstract class WaterAllergyManager {
    /**
     * @see LivingEntityMixin#chestCavityBeyond$aiStep
     * <p>
     * 为了兼容性其他mod，将原本的isSensitiveToWater逻辑一并修改
     * </p>
     */
    @Inject(
        method = "isSensitiveToWater()Z",
        at = @At("HEAD"),
        cancellable = true
    )
    public void chestCavityBeyond$isSensitiveToWater(CallbackInfoReturnable<Boolean> cir) {
        cir.setReturnValue(OrganAttributeUtil.isWaterAllergy(chestCavityBeyond$self()));
    }

    // 多目标包含父子类，重映射后的辅助方法需要允许子类访问。
    @Unique
    protected LivingEntity chestCavityBeyond$self() {
        return (LivingEntity) (Object) this;
    }
}
