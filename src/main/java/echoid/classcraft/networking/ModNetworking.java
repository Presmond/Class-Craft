package echoid.classcraft.networking;

import echoid.classcraft.ClassCraft;
import echoid.classcraft.commands.ModCommands;
import net.minecraft.world.entity.player.Player;

public class ModNetworking {
    public static void openClassMenu(Player player){
        ClassCraft.LOGGER.info(player.getPlainTextName() + " is me!");
    }
}
