package net.zhaiji.chestcavitybeyond.core.manager;

import net.minecraft.world.item.Item;
import net.zhaiji.chestcavitybeyond.api.capability.Organ;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class OrganManager {
    private static final Map<Item, Organ> ORGAN_REGISTRY = new HashMap<>();

    public static Map<Item, Organ> getRegisteredOrgans() {
        return Collections.unmodifiableMap(new HashMap<>(ORGAN_REGISTRY));
    }

    public static Organ getOrgan(Item item) {
        return ORGAN_REGISTRY.get(item);
    }

    public static void registerOrgan(Item item, Organ organ) {
        ORGAN_REGISTRY.put(Objects.requireNonNull(item, "item"), Objects.requireNonNull(organ, "organ"));
    }

    public static boolean removeOrgan(Item item) {
        return ORGAN_REGISTRY.remove(item) != null;
    }
}
