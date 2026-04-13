package com.jeff.petsnatural;

import com.jeff.pets.PetsInitializer;
import com.jeff.pets.mob.custom.aquatic.DumboOctopus;
import com.jeff.pets.mob.custom.aquatic.Koi;
import com.jeff.pets.mob.custom.aquatic.Stingray;
import net.fabricmc.fabric.api.biome.v1.BiomeModifications;
import net.fabricmc.fabric.api.biome.v1.BiomeSelectors;
import net.minecraft.core.BlockPos;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.tags.BiomeTags;
import net.minecraft.tags.FluidTags;
import net.minecraft.tags.StructureTags;
import net.minecraft.tags.TagKey;
import net.minecraft.util.RandomSource;
import net.minecraft.util.SpawnUtil;
import net.minecraft.world.entity.*;
import net.minecraft.world.entity.animal.Animal;
import net.minecraft.world.entity.animal.fish.Salmon;
import net.minecraft.world.entity.animal.fish.WaterAnimal;
import net.minecraft.world.entity.animal.squid.Squid;
import net.minecraft.world.level.LevelAccessor;
import net.minecraft.world.level.ServerLevelAccessor;
import net.minecraft.world.level.biome.Biome;
import net.minecraft.world.level.biome.Biomes;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.levelgen.Heightmap;
import org.jetbrains.annotations.NotNull;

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
        //either the spawnplacementtype was the issue or the boolean below
        BiomeModifications.addSpawn(BiomeSelectors.tag(BiomeTags.IS_OCEAN),
                MobCategory.CREATURE, PetsInitializer.KOI, 300, 2, 4);
        BiomeModifications.addSpawn(BiomeSelectors.tag(BiomeTags.IS_DEEP_OCEAN),
                MobCategory.CREATURE, PetsInitializer.KOI, 200, 2, 4);
        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(Biomes.RIVER),
                MobCategory.CREATURE, PetsInitializer.KOI, 200, 2, 4);
        SpawnPlacements.register(PetsInitializer.KOI, SpawnPlacementTypes.NO_RESTRICTIONS,
                Heightmap.Types.OCEAN_FLOOR, PetSpawns::checkSurfaceWaterAnimalSpawnRules);

        BiomeModifications.addSpawn(BiomeSelectors.tag(BiomeTags.IS_OCEAN),
                MobCategory.CREATURE, PetsInitializer.DUMBO_OCTOPUS, 150, 2, 4);
        BiomeModifications.addSpawn(BiomeSelectors.tag(BiomeTags.IS_DEEP_OCEAN),
                MobCategory.CREATURE, PetsInitializer.DUMBO_OCTOPUS, 150, 2, 4);
        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(Biomes.RIVER),
                MobCategory.CREATURE, PetsInitializer.DUMBO_OCTOPUS, 150, 2, 4);
        SpawnPlacements.register(PetsInitializer.DUMBO_OCTOPUS, SpawnPlacementTypes.NO_RESTRICTIONS,
                Heightmap.Types.OCEAN_FLOOR, PetSpawns::checkSurfaceWaterAnimalSpawnRules);

        BiomeModifications.addSpawn(BiomeSelectors.tag(BiomeTags.IS_OCEAN),
                MobCategory.CREATURE, PetsInitializer.STINGRAY, 50, 2, 4);
        BiomeModifications.addSpawn(BiomeSelectors.tag(BiomeTags.IS_DEEP_OCEAN),
                MobCategory.CREATURE, PetsInitializer.STINGRAY, 50, 2, 4);
        BiomeModifications.addSpawn(BiomeSelectors.includeByKey(Biomes.RIVER),
                MobCategory.CREATURE, PetsInitializer.STINGRAY, 50, 2, 4);
        SpawnPlacements.register(PetsInitializer.STINGRAY, SpawnPlacementTypes.NO_RESTRICTIONS,
                Heightmap.Types.OCEAN_FLOOR, PetSpawns::checkSurfaceWaterAnimalSpawnRules);
}
    public static boolean checkSurfaceWaterAnimalSpawnRules(final EntityType<? extends @NotNull Entity> type, final LevelAccessor level, final EntitySpawnReason spawnReason, final BlockPos pos, final RandomSource random) {
        int seaLevel = level.getSeaLevel();
        int minSpawnLevel = seaLevel - 13;
        //return pos.getY() >= minSpawnLevel && pos.getY() <= seaLevel && level.getFluidState(pos.below()).is(FluidTags.WATER) && level.getBlockState(pos.above()).is(Blocks.WATER);
        return true;
    }
}
