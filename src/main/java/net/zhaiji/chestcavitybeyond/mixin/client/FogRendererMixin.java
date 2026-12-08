package net.zhaiji.chestcavitybeyond.mixin.client;

import net.minecraft.client.Camera;
import net.minecraft.client.DeltaTracker;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.fog.FogData;
import net.minecraft.client.renderer.fog.FogRenderer;
import net.minecraft.world.level.material.FogType;
import net.zhaiji.chestcavitybeyond.util.MixinUtil;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

@Mixin(FogRenderer.class)
public abstract class FogRendererMixin {
    @Inject(
        method = "setupFog(Lnet/minecraft/client/Camera;ILnet/minecraft/client/DeltaTracker;FLnet/minecraft/client/multiplayer/ClientLevel;)Lnet/minecraft/client/renderer/fog/FogData;",
        at = @At("RETURN")
    )
    public void chestCavityBeyond$setupFog(Camera camera, int renderDistance, DeltaTracker delta,
                                              float darkenWorld, ClientLevel level, CallbackInfoReturnable<FogData> cir) {
        if (camera.getFluidInCamera() == FogType.LAVA && MixinUtil.shouldClearLavaFog(camera.entity())) {
            FogData fog = cir.getReturnValue();
            float distance = renderDistance * 16.0F;
            fog.environmentalStart = distance * 0.05F;
            fog.environmentalEnd = Math.min(distance, 192.0F) * 0.5F;
        }
    }
}
