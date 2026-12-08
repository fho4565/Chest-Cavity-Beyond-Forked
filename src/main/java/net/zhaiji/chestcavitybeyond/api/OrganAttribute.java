package net.zhaiji.chestcavitybeyond.api;

import net.minecraft.world.entity.ai.attributes.RangedAttribute;

public class OrganAttribute extends RangedAttribute {
    boolean isBeneficial;

    public OrganAttribute(String descriptionId, double defaultValue, double minValue, double maxValue,boolean isBeneficial) {
        super(descriptionId, defaultValue, minValue, maxValue);
        this.isBeneficial = isBeneficial;
    }

    public boolean isBeneficial() {
        return isBeneficial;
    }
}
