package net.kaupenjoe.tutorial;

import net.fabricmc.api.ModInitializer;

import net.kaupenjoe.tutorial.block.ModBlocks;
import net.kaupenjoe.tutorial.item.ModItemGroups;
import net.kaupenjoe.tutorial.item.ModItems;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class TutorialMod implements ModInitializer {
	public static final String MOD_ID = "tutorialmod";

	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize() {
		ModItemGroups.registerItemGroups();
		ModItems.registerModItems();
		ModBlocks.registerModBlocks();
	}
}