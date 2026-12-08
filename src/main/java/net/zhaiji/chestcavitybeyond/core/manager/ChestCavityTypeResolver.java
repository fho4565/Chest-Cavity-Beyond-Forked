package net.zhaiji.chestcavitybeyond.core.manager;

import net.minecraft.tags.EntityTypeTags;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.equine.Horse;
import net.minecraft.world.entity.animal.equine.Llama;
import net.minecraft.world.entity.animal.feline.Cat;
import net.minecraft.world.entity.animal.feline.Ocelot;
import net.minecraft.world.entity.animal.fish.AbstractFish;
import net.minecraft.world.entity.animal.fish.WaterAnimal;
import net.minecraft.world.entity.animal.frog.Frog;
import net.minecraft.world.entity.animal.goat.Goat;
import net.minecraft.world.entity.animal.golem.IronGolem;
import net.minecraft.world.entity.animal.golem.SnowGolem;
import net.minecraft.world.entity.animal.polarbear.PolarBear;
import net.minecraft.world.entity.animal.rabbit.Rabbit;
import net.minecraft.world.entity.animal.sniffer.Sniffer;
import net.minecraft.world.entity.animal.turtle.Turtle;
import net.minecraft.world.entity.boss.enderdragon.EnderDragon;
import net.minecraft.world.entity.boss.wither.WitherBoss;
import net.minecraft.world.entity.monster.Blaze;
import net.minecraft.world.entity.monster.Creeper;
import net.minecraft.world.entity.monster.ElderGuardian;
import net.minecraft.world.entity.monster.EnderMan;
import net.minecraft.world.entity.monster.Ghast;
import net.minecraft.world.entity.monster.Guardian;
import net.minecraft.world.entity.monster.MagmaCube;
import net.minecraft.world.entity.monster.Ravager;
import net.minecraft.world.entity.monster.Shulker;
import net.minecraft.world.entity.monster.Slime;
import net.minecraft.world.entity.monster.breeze.Breeze;
import net.minecraft.world.entity.monster.hoglin.Hoglin;
import net.minecraft.world.entity.monster.skeleton.AbstractSkeleton;
import net.minecraft.world.entity.monster.skeleton.WitherSkeleton;
import net.minecraft.world.entity.monster.spider.CaveSpider;
import net.minecraft.world.entity.monster.spider.Spider;
import net.minecraft.world.entity.monster.warden.Warden;
import net.minecraft.world.entity.monster.zombie.Zombie;
import net.zhaiji.chestcavitybeyond.api.ChestCavityType;

final class ChestCavityTypeResolver {
    private ChestCavityTypeResolver() {
    }

    static ChestCavityType resolveAndRegister(LivingEntity entity) {
        EntityType<? extends LivingEntity> entityType = (EntityType<? extends LivingEntity>) entity.getType();
        // Data-driven amphibious classification has priority over all fallback checks.
        if (entityType.builtInRegistryHolder().is(EntityTypeTagManager.AMPHIBIOUS)) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.AMPHIBIOUS);
        }

        // Child classes must precede their parent classes and broad entity categories.
        if (entity instanceof ElderGuardian) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.ELDER_GUARDIAN);
        }
        if (entity instanceof Guardian) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.GUARDIAN);
        }
        if (entity instanceof WitherSkeleton) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.WITHER_SKELETON);
        }
        if (entity instanceof AbstractSkeleton) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.SKELETON);
        }
        if (entity instanceof CaveSpider) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.CAVE_SPIDER);
        }
        if (entity instanceof Spider) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.SPIDER);
        }
        if (entityType.builtInRegistryHolder().is(EntityTypeTags.ARTHROPOD)) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.ARTHROPOD);
        }
        if (entity instanceof Zombie || entityType.builtInRegistryHolder().is(EntityTypeTags.UNDEAD)) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.UNDEAD);
        }
        if (entity instanceof Creeper) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.CREEPER);
        }
        if (entity instanceof Blaze) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.BLAZE);
        }
        if (entity instanceof Ravager) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.RAVAGER);
        }
        if (entity instanceof EnderMan) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.ENDER);
        }
        if (entity instanceof EnderDragon) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.ENDER_DRAGON);
        }
        if (entity instanceof Ghast) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.GHAST);
        }
        if (entity instanceof WitherBoss) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.WITHER);
        }
        if (entity instanceof Shulker) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.SHULKER);
        }
        if (entity instanceof IronGolem) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.IRON_GOLEM);
        }
        if (entity instanceof SnowGolem) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.SNOW_GOLEM);
        }
        if (entity instanceof Breeze) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.BREEZE);
        }
        if (entity instanceof MagmaCube) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.MAGMA_CUBE);
        }
        if (entity instanceof Slime) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.SLIME);
        }
        if (entity instanceof Warden) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.WARDEN);
        }
        if (entity instanceof Llama) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.LLAMA);
        }
        if (entity instanceof Hoglin) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.HOGLIN);
        }
        if (entity instanceof PolarBear || entity instanceof Sniffer) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.BRUTE_ANIMAL);
        }
        if (entity instanceof Cat || entity instanceof Ocelot || entity instanceof Horse) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.SWIFT_ANIMAL);
        }
        if (entity instanceof Goat) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.LEAPING_ANIMAL);
        }
        if (entity instanceof Turtle) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.TURTLE);
        }
        if (entity instanceof Frog) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.FROG);
        }
        if (entity instanceof Rabbit) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.RABBIT);
        }
        if (entity instanceof AbstractFish) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.FISH);
        }
        // Aquatic categories precede land-animal fallback because some aquatic entities extend Animal.
        if (
            entity instanceof WaterAnimal
            || entityType.getCategory() == MobCategory.WATER_CREATURE
            || entityType.getCategory() == MobCategory.WATER_AMBIENT
            || entityType.getCategory() == MobCategory.UNDERGROUND_WATER_CREATURE
        ) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.AQUATIC);
        }
        if (entity instanceof Animal || entityType.getCategory() == MobCategory.CREATURE) {
            return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.ANIMAL);
        }
        return ChestCavityTypeManager.registerEntity(entityType, ChestCavityTypeManager.HUMAN);
    }
}
