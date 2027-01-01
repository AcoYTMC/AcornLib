package net.acoyt.acornlib.impl.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import net.acoyt.acornlib.impl.cca.entity.AcornData;
import net.acoyt.acornlib.impl.util.AcornUtil;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

import static net.acoyt.acornlib.impl.cca.entity.AcornData.KEY;
import static net.minecraft.commands.Commands.argument;
import static net.minecraft.commands.Commands.literal;

//? if > 26.3 {
import net.minecraft.commands.CommandPermissionLevels;
import net.minecraft.commands.arguments.BooleanArgument;
//?} else {
/*import com.mojang.brigadier.arguments.BoolArgumentType;
*///? }

/**
 * @author AcoYT
 */
//~ if > 26.3 'BoolArgumentType' -> 'BooleanArgument' {
public class HudDataCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext ignoredContext, Commands.CommandSelection ignoredSelection) {
        dispatcher.register(literal("hud_data")
                //? if > 26.3 {
                .requires(Commands.hasPermission(CommandPermissionLevels.LEVEL_GAMEMASTERS))
                //? } else {
                /*.requires(AcornUtil::hasPermissions)
                *///? }
                .then(argument("players", EntityArgument.players())
                        .then(literal("all")
                                .then(argument("value", BooleanArgument.bool())
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BooleanArgument.getBool(context, "value");

                                                data.setAll(value);
                                                context.getSource().sendSuccess(() -> Component.translatable("command.acornlib.hud_data.set", "all", String.valueOf(value)), true);
                                            }

                                            return Command.SINGLE_SUCCESS;
                                        })
                                )
                        ).then(literal("overlays")
                                .then(argument("value", BooleanArgument.bool())
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BooleanArgument.getBool(context, "value");

                                                if (data.overlays != value) {
                                                    data.overlays = value;
                                                    data.sync();
                                                    context.getSource().sendSuccess(() -> Component.translatable("command.acornlib.hud_data.set", "overlays", String.valueOf(value)), true);
                                                }
                                            }

                                            return Command.SINGLE_SUCCESS;
                                        })
                                )
                        ).then(literal("crosshair")
                                .then(argument("value", BooleanArgument.bool())
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BooleanArgument.getBool(context, "value");

                                                if (data.crosshair != value) {
                                                    data.crosshair = value;
                                                    data.sync();
                                                    context.getSource().sendSuccess(() -> Component.translatable("command.acornlib.hud_data.set", "crosshair", String.valueOf(value)), true);
                                                }
                                            }

                                            return Command.SINGLE_SUCCESS;
                                        })
                                )
                        ).then(literal("hotbar")
                                .then(argument("value", BooleanArgument.bool())
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BooleanArgument.getBool(context, "value");

                                                if (data.hotbar != value) {
                                                    data.hotbar = value;
                                                    data.sync();
                                                    context.getSource().sendSuccess(() -> Component.translatable("command.acornlib.hud_data.set", "hotbar", String.valueOf(value)), true);
                                                }
                                            }

                                            return Command.SINGLE_SUCCESS;
                                        })
                                )
                        ).then(literal("armor")
                                .then(argument("value", BooleanArgument.bool())
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BooleanArgument.getBool(context, "value");

                                                if (data.armor != value) {
                                                    data.armor = value;
                                                    data.sync();
                                                    context.getSource().sendSuccess(() -> Component.translatable("command.acornlib.hud_data.set", "armor", String.valueOf(value)), true);
                                                }
                                            }

                                            return Command.SINGLE_SUCCESS;
                                        })
                                )
                        ).then(literal("health")
                                .then(argument("value", BooleanArgument.bool())
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BooleanArgument.getBool(context, "value");

                                                if (data.health != value) {
                                                    data.health = value;
                                                    data.sync();
                                                    context.getSource().sendSuccess(() -> Component.translatable("command.acornlib.hud_data.set", "health", String.valueOf(value)), true);
                                                }
                                            }

                                            return Command.SINGLE_SUCCESS;
                                        })
                                )
                        ).then(literal("hunger")
                                .then(argument("value", BooleanArgument.bool())
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BooleanArgument.getBool(context, "value");

                                                if (data.hunger != value) {
                                                    data.hunger = value;
                                                    data.sync();
                                                    context.getSource().sendSuccess(() -> Component.translatable("command.acornlib.hud_data.set", "hunger", String.valueOf(value)), true);
                                                }
                                            }

                                            return Command.SINGLE_SUCCESS;
                                        })
                                )
                        ).then(literal("bubbles")
                                .then(argument("value", BooleanArgument.bool())
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BooleanArgument.getBool(context, "value");

                                                if (data.bubbles != value) {
                                                    data.bubbles = value;
                                                    data.sync();
                                                    context.getSource().sendSuccess(() -> Component.translatable("command.acornlib.hud_data.set", "bubbles", String.valueOf(value)), true);
                                                }
                                            }

                                            return Command.SINGLE_SUCCESS;
                                        })
                                )
                        ).then(literal("experience")
                                .then(argument("value", BooleanArgument.bool())
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BooleanArgument.getBool(context, "value");

                                                if (data.experience != value) {
                                                    data.experience = value;
                                                    data.sync();
                                                    context.getSource().sendSuccess(() -> Component.translatable("command.acornlib.hud_data.set", "experience", String.valueOf(value)), true);
                                                }
                                            }

                                            return Command.SINGLE_SUCCESS;
                                        })
                                )
                        ).then(literal("effects")
                                .then(argument("value", BooleanArgument.bool())
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BooleanArgument.getBool(context, "value");

                                                if (data.effects != value) {
                                                    data.effects = value;
                                                    data.sync();
                                                    context.getSource().sendSuccess(() -> Component.translatable("command.acornlib.hud_data.set", "effects", String.valueOf(value)), true);
                                                }
                                            }

                                            return Command.SINGLE_SUCCESS;
                                        })
                                )
                        ).then(literal("bossbar")
                                .then(argument("value", BooleanArgument.bool())
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BooleanArgument.getBool(context, "value");

                                                if (data.bossbar != value) {
                                                    data.bossbar = value;
                                                    data.sync();
                                                    context.getSource().sendSuccess(() -> Component.translatable("command.acornlib.hud_data.set", "bossbar", String.valueOf(value)), true);
                                                }
                                            }

                                            return Command.SINGLE_SUCCESS;
                                        })
                                )
                        ).then(literal("debugHud")
                                .then(argument("value", BooleanArgument.bool())
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BooleanArgument.getBool(context, "value");

                                                if (data.debugHud != value) {
                                                    data.debugHud = value;
                                                    data.sync();
                                                    context.getSource().sendSuccess(() -> Component.translatable("command.acornlib.hud_data.set", "debugHud", String.valueOf(value)), true);
                                                }
                                            }

                                            return Command.SINGLE_SUCCESS;
                                        })
                                )
                        ).then(literal("sidebar")
                                .then(argument("value", BooleanArgument.bool())
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BooleanArgument.getBool(context, "value");

                                                if (data.sidebar != value) {
                                                    data.sidebar = value;
                                                    data.sync();
                                                    context.getSource().sendSuccess(() -> Component.translatable("command.acornlib.hud_data.set", "sidebar", String.valueOf(value)), true);
                                                }
                                            }

                                            return Command.SINGLE_SUCCESS;
                                        })
                                )
                        ).then(literal("titles")
                                .then(argument("value", BooleanArgument.bool())
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BooleanArgument.getBool(context, "value");

                                                if (data.titles != value) {
                                                    data.titles = value;
                                                    data.sync();
                                                    context.getSource().sendSuccess(() -> Component.translatable("command.acornlib.hud_data.set", "titles", String.valueOf(value)), true);
                                                }
                                            }

                                            return Command.SINGLE_SUCCESS;
                                        })
                                )
                        ).then(literal("chat")
                                .then(argument("value", BooleanArgument.bool())
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BooleanArgument.getBool(context, "value");

                                                if (data.chat != value) {
                                                    data.chat = value;
                                                    data.sync();
                                                    context.getSource().sendSuccess(() -> Component.translatable("command.acornlib.hud_data.set", "chat", String.valueOf(value)), true);
                                                }
                                            }

                                            return Command.SINGLE_SUCCESS;
                                        })
                                )
                        ).then(literal("players")
                                .then(argument("value", BooleanArgument.bool())
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BooleanArgument.getBool(context, "value");

                                                if (data.players != value) {
                                                    data.players = value;
                                                    data.sync();
                                                    context.getSource().sendSuccess(() -> Component.translatable("command.acornlib.hud_data.set", "players", String.valueOf(value)), true);
                                                }
                                            }

                                            return Command.SINGLE_SUCCESS;
                                        })
                                )
                        ).then(literal("subtitles")
                                .then(argument("value", BooleanArgument.bool())
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BooleanArgument.getBool(context, "value");

                                                if (data.subtitles != value) {
                                                    data.subtitles = value;
                                                    data.sync();
                                                    context.getSource().sendSuccess(() -> Component.translatable("command.acornlib.hud_data.set", "subtitles", String.valueOf(value)), true);
                                                }
                                            }

                                            return Command.SINGLE_SUCCESS;
                                        })
                                )
                        ).then(literal("tooltip")
                                .then(argument("value", BooleanArgument.bool())
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BooleanArgument.getBool(context, "value");

                                                if (data.tooltip != value) {
                                                    data.tooltip = value;
                                                    data.sync();
                                                    context.getSource().sendSuccess(() -> Component.translatable("command.acornlib.hud_data.set", "tooltip", String.valueOf(value)), true);
                                                }
                                            }

                                            return Command.SINGLE_SUCCESS;
                                        })
                                )
                        )
                )
        );
    }
}
//~ }