package echoid.classcraft.networking;

import echoid.classcraft.ClassCraft;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.RegistryFriendlyByteBuf;
import net.minecraft.resources.Identifier;
import org.jetbrains.annotations.NotNull;

public record OpenClassMenuPayload() implements CustomPacketPayload {

    public static final Type<@NotNull OpenClassMenuPayload> TYPE =
            new Type<>(Identifier.fromNamespaceAndPath(
                    ClassCraft.MOD_ID, "open_class_menu"
            ));

    public static final StreamCodec<@NotNull RegistryFriendlyByteBuf, @NotNull OpenClassMenuPayload> CODEC =
            StreamCodec.unit(new OpenClassMenuPayload());

    @Override
    public @NotNull Type<? extends @NotNull CustomPacketPayload> type() {
        return TYPE;
    }
}