package echoid.classcraft;

import echoid.classcraft.block.ModBlocks;
import echoid.classcraft.commands.ModCommands;
import echoid.classcraft.item.ModItems;
import echoid.classcraft.networking.ModNetworking;
import net.fabricmc.api.ModInitializer;

import net.minecraft.resources.Identifier;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ClassCraft implements ModInitializer {
	public static final String MOD_ID = "class-craft";
	public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

	@Override
	public void onInitialize(){
        ModItems.registerModItems();
        ModBlocks.registerModBlocks();
        ModCommands.registerCommands();
        ModNetworking.registerPackets();
    }

	public static Identifier id(String path) {
		return Identifier.fromNamespaceAndPath(MOD_ID, path);
	}
}

