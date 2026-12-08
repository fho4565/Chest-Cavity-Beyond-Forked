package net.zhaiji.chestcavitybeyond.core.attachment;

import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.neoforge.client.network.ClientPacketDistributor;
import net.neoforged.neoforge.network.PacketDistributor;
import net.zhaiji.chestcavitybeyond.network.client.packet.SyncChestCavityFlagsPacket;
import net.zhaiji.chestcavitybeyond.network.common.packet.SyncSelectedSlotPacket;
import net.zhaiji.chestcavitybeyond.register.InitAttachmentType;

final class ChestCavityDataSynchronizer {
    private ChestCavityDataSynchronizer() {
    }

    static void syncAttachment(ChestCavityData data) {
        LivingEntity owner = data.getOwner();
        if (owner != null) {
            owner.syncData(InitAttachmentType.CHEST_CAVITY);
        }
    }

    static void syncSelectedSlot(ChestCavityData data) {
        LivingEntity owner = data.getOwner();
        if (owner == null) {
            return;
        }

        SyncSelectedSlotPacket packet = new SyncSelectedSlotPacket(data.getSelectedSlot());
        if (owner.level().isClientSide()) {
            ClientPacketDistributor.sendToServer(packet);
        } else if (owner instanceof ServerPlayer serverPlayer) {
            PacketDistributor.sendToPlayer(serverPlayer, packet);
        }
    }

    static void syncFlags(ChestCavityData data) {
        LivingEntity owner = data.getOwner();
        if (owner == null || owner.level().isClientSide()) {
            return;
        }

        PacketDistributor.sendToPlayersTrackingEntityAndSelf(
            owner,
            new SyncChestCavityFlagsPacket(owner.getId(), data.isNeedBreath(), data.isNeedHealth())
        );
    }
}
