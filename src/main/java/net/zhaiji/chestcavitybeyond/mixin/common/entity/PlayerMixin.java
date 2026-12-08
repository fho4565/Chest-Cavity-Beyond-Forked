package net.zhaiji.chestcavitybeyond.mixin.common.entity;

import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.mojang.authlib.GameProfile;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.food.FoodData;
import net.minecraft.world.level.Level;
import net.zhaiji.chestcavitybeyond.core.mixinapi.IFoodData;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(Player.class)
public abstract class PlayerMixin extends LivingEntity {
    @Shadow
    protected FoodData foodData;

    public PlayerMixin(EntityType<? extends LivingEntity> entityType, Level level) {
        super(entityType, level);
    }

    @Inject(
        method = "<init>(Lnet/minecraft/world/level/Level;Lcom/mojang/authlib/GameProfile;)V",
        at = @At("RETURN")
    )
    public void chestCavityBeyond$init(Level level, GameProfile gameProfile, CallbackInfo ci) {
        ((IFoodData) foodData).setPlayer(chestCavityBeyond$self());
    }

    @ModifyExpressionValue(
        method = "getDesiredPose()Lnet/minecraft/world/entity/Pose;",
        at = @At(
            value = "INVOKE",
            target = "Lnet/minecraft/world/entity/player/Player;isShiftKeyDown()Z"
        )
    )
    public boolean chestCavityBeyond$getDesiredPose(boolean original) {
        // 如果重力小于等于0，且不在地面，不会蹲下
        return original && !(getBlockStateOn().isAir() && getAttributeValue(Attributes.GRAVITY) <= 0);
    }

    @Unique
    private Player chestCavityBeyond$self() {
        return (Player) (Object) this;
    }
}
