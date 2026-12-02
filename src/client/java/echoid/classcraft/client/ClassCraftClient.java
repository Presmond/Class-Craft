package echoid.classcraft.client;

import echoid.classcraft.ClassCraft;
import echoid.classcraft.client.Menu.custom.ClassSelectionScreen;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.minecraft.client.Minecraft;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.network.chat.Component;

public class ClassCraftClient implements ClientModInitializer {
    @Override
	public void onInitializeClient() {
        ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> {
            client.execute(() -> {
                client.setScreenAndShow(
                        new ClassSelectionScreen(
                                Component.literal("Class selection screen")
                        )
                );
            });
        });
    }
}