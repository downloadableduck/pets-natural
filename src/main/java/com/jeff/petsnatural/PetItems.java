package com.jeff.petsnatural;

import com.jeff.pets.PetsInitializer;
import net.fabricmc.fabric.api.creativetab.v1.CreativeModeTabEvents;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SpawnEggItem;
import net.minecraft.world.item.component.ItemAttributeModifiers;

import java.util.function.Function;

public class PetItems {
    public static <T extends Item> T register(String name, Function<Item.Properties, T> itemFactory, Item.Properties settings) {
        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, Identifier.fromNamespaceAndPath(PetsNatural.MOD_ID, name));

        T item = itemFactory.apply(settings.setId(itemKey));

        Registry.register(BuiltInRegistries.ITEM, itemKey, item);
        return item;
    }

    public static final Item DUCK_SPAWN_EGG = register("duck_spawn_egg", SpawnEggItem::new, new Item.Properties()
            .spawnEgg(PetsInitializer.DUCK));

    public static final Item PENGUIN_SPAWN_EGG = register("penguin_spawn_egg", SpawnEggItem::new, new Item.Properties()
            .spawnEgg(PetsInitializer.PENGUIN));

    public static final Item RACOON_SPAWN_EGG = register("racoon_spawn_egg", SpawnEggItem::new, new Item.Properties()
            .spawnEgg(PetsInitializer.RACOON));

    public static void initialize() {
        CreativeModeTabEvents.modifyOutputEvent(CreativeModeTabs.SPAWN_EGGS)
                .register((itemGroup) -> {
                    itemGroup.accept(DUCK_SPAWN_EGG);
                    itemGroup.accept(PENGUIN_SPAWN_EGG);
                    itemGroup.accept(RACOON_SPAWN_EGG);
                });

    }
}
