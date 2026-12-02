
package echoid.classcraft.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import echoid.classcraft.ClassCraft;
import echoid.classcraft.networking.ModNetworking;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.network.chat.TextColor;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.server.permissions.Permissions;

public class ModCommands {
    private static int executeClassMenuCommand(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer player = context.getSource().getPlayerOrException();
        openClassMenu(player);
        ModNetworking.openClassMenu(player);
        return Command.SINGLE_SUCCESS;
    }

    private static int executeClassMenuCommandForPlayer(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer player = EntityArgument.getPlayer(context, "player");
        openClassMenu(player);
        ModNetworking.openClassMenu(player);
        return Command.SINGLE_SUCCESS;
    }

    private static int openClassMenu(ServerPlayer player) {
        player.sendSystemMessage(Component.literal("Opening Menu").withColor(TextColor.GRAY));
        return Command.SINGLE_SUCCESS;
    }

    public static void registerCommands() {
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("classmenu")
                    .requires(source -> source.permissions()
                            .hasPermission(Permissions.COMMANDS_MODERATOR))
                    .executes(ModCommands::executeClassMenuCommand)
                    .then(Commands.argument("player", EntityArgument.player())
                            .executes(ModCommands::executeClassMenuCommandForPlayer))
            );
        });
    }
}
