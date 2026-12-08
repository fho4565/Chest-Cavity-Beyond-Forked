package net.zhaiji.chestcavitybeyond.mixin.common.entity;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.injector.v2.WrapWithCondition;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.animal.golem.AbstractGolem;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.level.Level;
import net.minecraft.world.phys.Vec3;
import net.zhaiji.chestcavitybeyond.register.InitAttribute;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(IronGolem.class)
public abstract class IronGolemMixin extends AbstractGolem {
    public IronGolemMixin(EntityType<? extends AbstractGolem> entityType, Level level) {
        super(entityType, level);
    }

    /**
     * 根据{@link InitAttribute#IRON_REPAIR}属性，判断是否可以回复生命值
     */
    @ModifyExpressionValue(
        method = "mobInteract(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult;",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/item/ItemStack;is(Ljava/lang/Object;)Z"
        )
    )
    public boolean chestCavityBeyond$mobInteract(boolean original) {
        return original && getAttributeValue(InitAttribute.IRON_REPAIR) > 0;
    }

    /**
     * 根据{@link InitAttribute#IRON_REPAIR}属性，修改回复生命值
     */
    @Redirect(
        method = "mobInteract(Lnet/minecraft/world/entity/player/Player;Lnet/minecraft/world/InteractionHand;)Lnet/minecraft/world/InteractionResult;",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/animal/golem/IronGolem;heal(F)V"
        )
    )
    public void chestCavityBeyond$mobInteract$heal(IronGolem instance, float v) {
        instance.heal((float) (2.5 * instance.getAttributeValue(InitAttribute.IRON_REPAIR)));
    }


    /**
     * 此方法的实现转到{@link LivingEntityMixin#chestCavityBeyond$hurtServer(ServerLevel, DamageSource, float, CallbackInfoReturnable)}
     */
    @WrapWithCondition(
        method = "doHurtTarget(Lnet/minecraft/server/level/ServerLevel;Lnet/minecraft/world/entity/Entity;)Z",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/Entity;setDeltaMovement(Lnet/minecraft/world/phys/Vec3;)V"
        )
    )
    public boolean chestCavityBeyond$doHurtTarget(Entity instance, Vec3 deltaMovement) {
        return false;
    }
}
