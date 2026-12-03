package echoid.classcraft.networking;

import net.fabricmc.fabric.api.networking.v1.PayloadTypeRegistry;
import net.fabricmc.fabric.api.networking.v1.ServerPlayNetworking;
import net.minecraft.server.level.ServerPlayer;

public class ModNetworking {

    public static void registerPackets() {
        PayloadTypeRegistry.clientboundPlay().register(
                OpenClassMenuPayload.TYPE,
                OpenClassMenuPayload.CODEC
        );
    }

    public static void openClassMenu(ServerPlayer player) {
        ServerPlayNetworking.send(
                player,
                new OpenClassMenuPayload()
        );
    }
}