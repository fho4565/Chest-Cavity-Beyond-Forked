package net.zhaiji.chestcavitybeyond.core.attachment;

import net.minecraft.nbt.CompoundTag;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.storage.ValueInput;
import net.minecraft.world.level.storage.ValueOutput;
import net.neoforged.neoforge.attachment.IAttachmentHolder;
import net.zhaiji.chestcavitybeyond.api.task.IChestCavityTask;
import net.zhaiji.chestcavitybeyond.api.task.ISerializableTask;
import net.zhaiji.chestcavitybeyond.core.manager.TaskManager;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.function.Predicate;

final class ChestCavityTaskController {
    private final ChestCavityData data;
    private final List<IChestCavityTask> tasks = new ArrayList<>();

    ChestCavityTaskController(ChestCavityData data) {
        this.data = data;
    }

    void serialize(ValueOutput output) {
        ValueOutput.ValueOutputList savedTasks = output.childrenList("tasks");
        for (IChestCavityTask task : tasks) {
            if (task instanceof ISerializableTask serializableTask) {
                ValueOutput savedTask = savedTasks.addChild();
                savedTask.store("type", Identifier.CODEC, serializableTask.getType());
                savedTask.store("data", CompoundTag.CODEC, serializableTask.serializeNBT(owner().registryAccess()));
            }
        }
    }

    void deserialize(ValueInput input) {
        LivingEntity owner = data.getOwner();
        if (owner == null || owner.level().isClientSide()) {
            return;
        }

        tasks.clear();
        for (ValueInput savedTask : input.childrenListOrEmpty("tasks")) {
            Optional<Identifier> taskType = savedTask.read("type", Identifier.CODEC);
            if (taskType.isEmpty()) {
                continue;
            }

            CompoundTag taskData = savedTask.read("data", CompoundTag.CODEC).orElseGet(CompoundTag::new);
            IChestCavityTask task = TaskManager.deserializeTask(data, taskType.get(), owner.registryAccess(), taskData);
            if (task != null) {
                tasks.add(task);
            }
        }
    }

    void tick() {
        LivingEntity owner = owner();
        Iterator<IChestCavityTask> taskIterator = tasks.iterator();
        while (taskIterator.hasNext()) {
            IChestCavityTask task = taskIterator.next();
            task.tick(owner);
            if (task.canRemove(owner)) {
                task.onRemoved(owner);
                taskIterator.remove();
            }
        }
    }

    void add(IChestCavityTask task) {
        tasks.add(Objects.requireNonNull(task, "task"));
        task.onAdded(owner());
    }

    List<IChestCavityTask> getTasks() {
        return List.copyOf(tasks);
    }

    boolean hasTaskIf(Predicate<IChestCavityTask> predicate) {
        return tasks.stream().anyMatch(predicate);
    }

    Optional<IChestCavityTask> getFirstTaskIf(Predicate<IChestCavityTask> predicate) {
        return tasks.stream().filter(predicate).findFirst();
    }

    boolean removeTaskIf(Predicate<IChestCavityTask> predicate) {
        Iterator<IChestCavityTask> taskIterator = tasks.iterator();
        while (taskIterator.hasNext()) {
            IChestCavityTask task = taskIterator.next();
            if (predicate.test(task)) {
                task.onRemoved(owner());
                taskIterator.remove();
                return true;
            }
        }
        return false;
    }

    boolean remove(IChestCavityTask task) {
        Iterator<IChestCavityTask> taskIterator = tasks.iterator();
        while (taskIterator.hasNext()) {
            IChestCavityTask currentTask = taskIterator.next();
            if (currentTask == task) {
                currentTask.onRemoved(owner());
                taskIterator.remove();
                return true;
            }
        }
        return false;
    }

    int removeTasks(Predicate<IChestCavityTask> predicate) {
        int removedTasks = 0;
        Iterator<IChestCavityTask> taskIterator = tasks.iterator();
        while (taskIterator.hasNext()) {
            IChestCavityTask task = taskIterator.next();
            if (predicate.test(task)) {
                task.onRemoved(owner());
                taskIterator.remove();
                removedTasks++;
            }
        }
        return removedTasks;
    }

    void clear() {
        Iterator<IChestCavityTask> taskIterator = tasks.iterator();
        while (taskIterator.hasNext()) {
            IChestCavityTask task = taskIterator.next();
            task.onRemoved(owner());
            taskIterator.remove();
        }
    }

    private LivingEntity owner() {
        return Objects.requireNonNull(data.getOwner(), "Chest cavity tasks require a living entity owner");
    }
}
