package net.zhaiji.chestcavitybeyond.api.event;

import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.neoforged.bus.api.Event;
import net.neoforged.fml.event.IModBusEvent;
import net.zhaiji.chestcavitybeyond.api.ChestCavityType;
import net.zhaiji.chestcavitybeyond.core.manager.ChestCavityTypeManager;

import java.util.Map;

public class ChestCavityRegisterCompletedEvent extends Event implements IModBusEvent {
    /**
     * 获取胸腔类型注册表
     *
     * @return 胸腔类型注册表
     */
    public Map<Identifier, ChestCavityType> getChestCavityTypes() {
        return ChestCavityTypeManager.getRegisteredTypes();
    }

    /**
     * 获取实体-胸腔类型映射
     *
     * @return 实体-胸腔类型映射
     */
    public Map<EntityType<? extends LivingEntity>, ChestCavityType> getEntityAssignments() {
        return ChestCavityTypeManager.getEntityAssignments();
    }

    public ChestCavityType registerChestCavityType(ChestCavityType chestCavityType) {
        return ChestCavityTypeManager.registerType(chestCavityType);
    }

    public boolean removeChestCavityType(Identifier typeId) {
        return ChestCavityTypeManager.removeType(typeId);
    }

    /**
     * 替换实体关联的胸腔类型
     *
     * @param entityType      实体类型
     * @param chestCavityType 胸腔类型
     */
    public void replaceEntityChestCavityType(EntityType<? extends LivingEntity> entityType, ChestCavityType chestCavityType) {
        ChestCavityTypeManager.assignEntityType(entityType, chestCavityType);
    }

    /**
     * 删除实体与胸腔类型的关联
     *
     * @param entityType 实体类型
     */
    public void removeEntityChestCavityType(EntityType<? extends LivingEntity> entityType) {
        ChestCavityTypeManager.removeEntityType(entityType);
    }
}
