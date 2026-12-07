package com.spring.extramob.entity;

import com.spring.extramob.ExtraMob;
import com.spring.extramob.entity.custom.*;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.entity.EntityType;
import net.minecraft.world.entity.MobCategory;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class ModEntities {
    public static final DeferredRegister<EntityType<?>> ENTITY_TYPES = DeferredRegister.createEntities(ExtraMob.MOD_ID);

    public static final ResourceKey<EntityType<?>> SANGLIER_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(ExtraMob.MOD_ID, "sanglier"));

    public static final ResourceKey<EntityType<?>> VOIDPROWLER_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(ExtraMob.MOD_ID, "voidprowler"));

    public static final ResourceKey<EntityType<?>> SEAHORSE_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(ExtraMob.MOD_ID, "seahorse"));

    public static final ResourceKey<EntityType<?>> SEAHORSE_PROJECTILE_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(ExtraMob.MOD_ID, "seahorse_projectile"));


    public static final ResourceKey<EntityType<?>> CUBEMOB_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(ExtraMob.MOD_ID, "cubemob"));

    public static final ResourceKey<EntityType<?>> PUFFBALL_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(ExtraMob.MOD_ID, "puffball"));

    public static final ResourceKey<EntityType<?>> WAR_TURTLE_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(ExtraMob.MOD_ID, "war_turtle_key"));

    public static final ResourceKey<EntityType<?>> GIRAFFE_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(ExtraMob.MOD_ID, "giraffe_key"));

    public static final ResourceKey<EntityType<?>> ROCK_KEY = ResourceKey.create(Registries.ENTITY_TYPE,
            Identifier.fromNamespaceAndPath(ExtraMob.MOD_ID, "rock_key"));

    public static final Supplier<EntityType<SanglierEntity>> SANGLIER = ENTITY_TYPES.register("sanglier",
            ()-> EntityType.Builder.of(SanglierEntity::new, MobCategory.CREATURE).sized(1,1).build(SANGLIER_KEY));

    public static final Supplier<EntityType<VoidProwlerEntity>> VOIDPROWLER = ENTITY_TYPES.register("voidprowler",
            ()-> EntityType.Builder.of(VoidProwlerEntity::new, MobCategory.MONSTER).sized(1,3).build(VOIDPROWLER_KEY));

    public static final Supplier<EntityType<SeahorseEntity>> SEAHORSE = ENTITY_TYPES.register("seahorse",
            ()-> EntityType.Builder.of(SeahorseEntity::new, MobCategory.MONSTER).sized(1,3).noLootTable().build(SEAHORSE_KEY));

    public static final Supplier<EntityType<SeaHorseProjectileEntity>> SEAHORSE_PROJECTILE =  ENTITY_TYPES.register("seahorse_projectile",
            () -> EntityType.Builder.<SeaHorseProjectileEntity>of(SeaHorseProjectileEntity::new,MobCategory.MISC).noLootTable().sized(0.15F,0.15F).build(SEAHORSE_PROJECTILE_KEY));

    public static final Supplier<EntityType<CubeMobEntity>> CUBEMOB = ENTITY_TYPES.register("cubemob",
            ()-> EntityType.Builder.of(CubeMobEntity::new, MobCategory.CREATURE).sized(1,1).build(CUBEMOB_KEY));

    public static final Supplier<EntityType<PuffBallEntity>> PUFFBALL = ENTITY_TYPES.register("puffball",
            ()-> EntityType.Builder.of(PuffBallEntity::new, MobCategory.CREATURE).sized(1,1).build(PUFFBALL_KEY));

    public static final Supplier<EntityType<WarTurtleEntity>> WAR_TURTLE = ENTITY_TYPES.register("war_turtle",
            ()-> EntityType.Builder.of(WarTurtleEntity::new, MobCategory.CREATURE).sized(1,1).noLootTable().build(WAR_TURTLE_KEY));

    public static final Supplier<EntityType<GiraffeEntity>> GIRAFFE = ENTITY_TYPES.register("giraffe",
            ()-> EntityType.Builder.of(GiraffeEntity::new, MobCategory.CREATURE).sized(1,1).noLootTable().build(GIRAFFE_KEY));

    public static final Supplier<EntityType<RockProjectileEntity>> ROCK = ENTITY_TYPES.register("rock",
            ()-> EntityType.Builder.<RockProjectileEntity>of(RockProjectileEntity::new, MobCategory.MISC).noLootTable().sized(0.15F,0.15F).build(ROCK_KEY));


    public static void register(IEventBus bus) {
        ENTITY_TYPES.register(bus);
    }

}
