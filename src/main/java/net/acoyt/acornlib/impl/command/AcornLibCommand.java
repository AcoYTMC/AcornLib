package net.acoyt.acornlib.impl.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import net.acoyt.acornlib.impl.AcornLib;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

import static net.minecraft.commands.Commands.argument;
import static net.minecraft.commands.Commands.literal;

/**
 * @author AcoYT
 */
public class AcornLibCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext ignoredContext, Commands.CommandSelection ignoredSelection) {
        dispatcher.register(literal("acornlib")
                .then(literal("isSupporter")
                        .then(argument("player", EntityArgument.player())
                                .executes(context -> {
                                    ServerPlayer player = EntityArgument.getPlayer(context, "player");

                                    context.getSource().sendSuccess(
                                            () -> Component.literal(player.getDisplayName().getString()
                                                    + (AcornLib.isSupporter(player) ? " is a supporter!" : " is not a supporter")),
                                            false
                                    );

                                    return Command.SINGLE_SUCCESS;
                                })
                        )
                )
        );
    }
}
