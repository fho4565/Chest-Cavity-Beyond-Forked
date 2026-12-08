package net.zhaiji.chestcavitybeyond.core.attachment;

import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.zhaiji.chestcavitybeyond.api.ChestCavitySize;
import net.zhaiji.chestcavitybeyond.api.ChestCavityType;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

final class ChestCavityDataPersistence {
    private ChestCavityDataPersistence() {
    }

    static void write(ChestCavityData data, ValueOutput output) {
        output.putBoolean("init", data.isInitialized());
        output.putInt("selectedSlot", data.getSelectedSlot());
        output.putBoolean("needBreath", data.isNeedBreath());
        output.putBoolean("needHealth", data.isNeedHealth());
        output.putInt("chestCavitySize", data.getSize().getId());

        ValueOutput.ValueOutputList items = output.childrenList("items");
        for (int slot = 0; slot < data.getSlots(); slot++) {
            ItemStack stack = data.getStackInSlot(slot);
            if (stack.isEmpty()) {
                continue;
            }

            ValueOutput item = items.addChild();
            item.putInt("slot", slot);
            item.store("stack", ItemStack.CODEC, stack);
        }
    }

    static void read(ChestCavityData data, ValueInput input) {
        ChestCavityType type = data.getType();
        ChestCavitySize defaultSize = type == null ? ChestCavitySize.DEFAULT_SIZE : type.getSize();
        ChestCavitySize size = input.getInt("chestCavitySize")
            .map(ChestCavitySize::byId)
            .orElse(defaultSize);
        List<ItemStack> stacks = new ArrayList<>(Collections.nCopies(size.getSlots(), ItemStack.EMPTY));

        for (ValueInput item : input.childrenListOrEmpty("items")) {
            int slot = item.getIntOr("slot", -1);
            if (slot < 0 || slot >= stacks.size()) {
                continue;
            }
            item.read("stack", ItemStack.CODEC).ifPresent(stack -> stacks.set(slot, stack));
        }

        data.restorePersistentState(
            input.getBooleanOr("init", false),
            input.getIntOr("selectedSlot", -1),
            input.getBooleanOr("needBreath", type != null && type.getNeedBreath()),
            input.getBooleanOr("needHealth", type != null && type.getNeedHealth()),
            size,
            stacks
        );
    }
}
