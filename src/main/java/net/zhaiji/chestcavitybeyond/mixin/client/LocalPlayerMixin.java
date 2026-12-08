package net.zhaiji.chestcavitybeyond.mixin.client;

import net.minecraft.client.player.LocalPlayer;
import net.minecraft.world.entity.ai.attributes.Attributes;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(LocalPlayer.class)
public abstract class LocalPlayerMixin {
    @Inject(
        method = "isCrouching()Z",
        at = @At("HEAD"),
        cancellable = true
    )
    public void chestCavityBeyond$isCrouching(CallbackInfoReturnable<Boolean> cir) {
        LocalPlayer player = chestCavityBeyond$self();

        if (!player.onGround() && player.getAttributeValue(Attributes.GRAVITY) <= 0) {
            cir.setReturnValue(false);
        }
    }

    @Unique
    private LocalPlayer chestCavityBeyond$self() {
        return (LocalPlayer) (Object) this;
    }
}