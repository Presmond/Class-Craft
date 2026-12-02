package echoid.classcraft.commands;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import net.fabricmc.fabric.api.command.v2.CommandRegistrationCallback;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.network.chat.Component;

public class ModCommands {
    // Command -> player
    // player -> UI

    Command<CommandSourceStack> classSelection = context -> {

        return 0;
    };

    public void registerCommand(){
        CommandRegistrationCallback.EVENT.register((dispatcher, registryAccess, environment) -> {
            dispatcher.register(Commands.literal("class_selection").executes(context -> {
                context.getSource().sendSuccess(() -> Component.literal("Called /class_selection"), false);
                return Command.SINGLE_SUCCESS;
            }));
        });
    }
}
