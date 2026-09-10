package com.jeff.petsnatural;

import com.jeff.pets.client.PetsClientInitializer;
import net.fabricmc.api.ModInitializer;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class PetsNatural implements ModInitializer {
	public static final String MOD_ID = "pets-natural";

	// This logger is used to write text to the console and the log file.
	// It is considered best practice to use your mod id as the logger's name.
	// That way, it's clear which mod wrote info, warnings, and errors.
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
        PetsClientInitializer.ADDONS.add(MOD_ID);

        PetSpawns.addPetSpawns();
        PetItems.initialize();

		// This code runs as soon as Minecraft is in a mod-load-ready state.
		// However, some things (like resources) may still be uninitialized.
		// Proceed with mild caution.

		LOGGER.info("quack v2 electric boogalo");
	}
}