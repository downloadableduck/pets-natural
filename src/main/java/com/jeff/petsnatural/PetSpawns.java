package com.jeff.petsnatural;

import com.jeff.pets.PetsInitializer;
import com.jeff.pets.custom.Racoon;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectionContext;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.fabricmc.fabric.api.resource.v1.reloader.ResourceReloaderKeys;
import net.minecraft.data.worldgen.Structures;
import net.minecraft.resources.ResourceKey;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.StructureTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.MobCategory;
import net.minecraft.world.entity.SpawnPlacementTypes;
import net.minecraft.world.entity.SpawnPlacements;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.polarbear.PolarBear;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.levelgen.Heightmap;
import net.minecraft.world.level.levelgen.structure.Structure;
import net.minecraft.world.level.levelgen.structure.StructureSet;

import java.util.function.Predicate;

import static net.minecraft.tags.PoiTypeTags.VILLAGE;

public class PetSpawns {
    public static void addPetSpawns() {
        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(Biomes.PLAINS, Biomes.CHERRY_GROVE, Biomes.BEACH, Biomes.DARK_FOREST, Biomes.FOREST, Biomes.SPARSE_JUNGLE),
                MobCategory.CREATURE, PetsInitializer.DUCK, 100, 2, 4);
        SpawnPlacements.register(PetsInitializer.DUCK, SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.WORLD_SURFACE, Animal::checkAnimalSpawnRules);

        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(Biomes.ICE_SPIKES, Biomes.SNOWY_SLOPES, Biomes.SNOWY_TAIGA, Biomes.SNOWY_PLAINS, Biomes.SNOWY_BEACH),
                MobCategory.AMBIENT, PetsInitializer.PENGUIN, 100, 1, 7);
        SpawnPlacements.register(PetsInitializer.PENGUIN, SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.WORLD_SURFACE, Animal::checkAnimalSpawnRules);

        BiomeModifications.addSpawn(BiomeSelectors.all(),
                MobCategory.AMBIENT, PetsInitializer.RACOON, 100, 1, 3);
        SpawnPlacements.register(PetsInitializer.RACOON, SpawnPlacementTypes.ON_GROUND,
                Heightmap.Types.WORLD_SURFACE, (racoon, serverLevel, reason, pos, random) -> {
                    boolean isInVillage;
                        isInVillage = ((ServerLevel) serverLevel).structureManager()
                                .getStructureWithPieceAt(pos, StructureTags.VILLAGE).isValid();
                    return isInVillage && Animal.checkAnimalSpawnRules(racoon, serverLevel, reason, pos, random);
                }
        );

    }
}
