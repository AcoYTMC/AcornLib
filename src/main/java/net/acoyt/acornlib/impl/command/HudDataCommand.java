package net.acoyt.acornlib.impl.command;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.arguments.BoolArgumentType;
import net.acoyt.acornlib.impl.cca.entity.AcornData;
import net.minecraft.commands.CommandBuildContext;
import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.BooleanArgument;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;

import static net.acoyt.acornlib.impl.cca.entity.AcornData.KEY;
import static net.minecraft.commands.Commands.argument;
import static net.minecraft.commands.Commands.literal;

/**
 * @author AcoYT
 */
public class HudDataCommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher, CommandBuildContext ignoredContext, Commands.CommandSelection ignoredSelection) {
        dispatcher.register(literal("hud_data")
                .then(argument("players", EntityArgument.players())
                        .then(literal("all")
                                //? if > 26.3 {
                                .then(argument("value", BooleanArgument.bool())
                                //? } else {
//                                .then(argument("value", BoolArgumentType.bool())
                                //? }
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BoolArgumentType.getBool(context, "value");

                                                data.setAll(value);
                                                context.getSource().sendSuccess(() -> Component.translatable("command.acornlib.hud_data.set", "all", String.valueOf(value)), true);
                                            }

                                            return Command.SINGLE_SUCCESS;
                                        })
                                )
                        ).then(literal("overlays")
                                //? if > 26.3 {
                                .then(argument("value", BooleanArgument.bool())
                                //? } else {
//                                .then(argument("value", BoolArgumentType.bool())
                                //? }
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BoolArgumentType.getBool(context, "value");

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
                                //? if > 26.3 {
                                .then(argument("value", BooleanArgument.bool())
                                //? } else {
//                                .then(argument("value", BoolArgumentType.bool())
                                //? }
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BoolArgumentType.getBool(context, "value");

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
                                //? if > 26.3 {
                                .then(argument("value", BooleanArgument.bool())
                                //? } else {
//                                .then(argument("value", BoolArgumentType.bool())
                                //? }
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BoolArgumentType.getBool(context, "value");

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
                                //? if > 26.3 {
                                .then(argument("value", BooleanArgument.bool())
                                //? } else {
//                                .then(argument("value", BoolArgumentType.bool())
                                //? }
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BoolArgumentType.getBool(context, "value");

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
                                //? if > 26.3 {
                                .then(argument("value", BooleanArgument.bool())
                                //? } else {
//                                .then(argument("value", BoolArgumentType.bool())
                                //? }
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BoolArgumentType.getBool(context, "value");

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
                                //? if > 26.3 {
                                .then(argument("value", BooleanArgument.bool())
                                //? } else {
//                                .then(argument("value", BoolArgumentType.bool())
                                //? }
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BoolArgumentType.getBool(context, "value");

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
                                //? if > 26.3 {
                                .then(argument("value", BooleanArgument.bool())
                                //? } else {
//                                .then(argument("value", BoolArgumentType.bool())
                                //? }
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BoolArgumentType.getBool(context, "value");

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
                                //? if > 26.3 {
                                .then(argument("value", BooleanArgument.bool())
                                //? } else {
//                                .then(argument("value", BoolArgumentType.bool())
                                //? }
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BoolArgumentType.getBool(context, "value");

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
                                //? if > 26.3 {
                                .then(argument("value", BooleanArgument.bool())
                                //? } else {
//                                .then(argument("value", BoolArgumentType.bool())
                                //? }
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BoolArgumentType.getBool(context, "value");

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
                                //? if > 26.3 {
                                .then(argument("value", BooleanArgument.bool())
                                //? } else {
//                                .then(argument("value", BoolArgumentType.bool())
                                //? }
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BoolArgumentType.getBool(context, "value");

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
                                //? if > 26.3 {
                                .then(argument("value", BooleanArgument.bool())
                                //? } else {
//                                .then(argument("value", BoolArgumentType.bool())
                                //?}
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BoolArgumentType.getBool(context, "value");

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
                                //? if > 26.3 {
                                .then(argument("value", BooleanArgument.bool())
                                //? } else {
//                                .then(argument("value", BoolArgumentType.bool())
                                //? }
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BoolArgumentType.getBool(context, "value");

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
                                //? if > 26.3 {
                                .then(argument("value", BooleanArgument.bool())
                                //? } else {
//                                .then(argument("value", BoolArgumentType.bool())
                                //? }
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BoolArgumentType.getBool(context, "value");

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
                                //? if > 26.3 {
                                .then(argument("value", BooleanArgument.bool())
                                //? } else {
//                                .then(argument("value", BoolArgumentType.bool())
                                //? }
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BoolArgumentType.getBool(context, "value");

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
                                //? if > 26.3 {
                                .then(argument("value", BooleanArgument.bool())
                                //? } else {
//                                .then(argument("value", BoolArgumentType.bool())
                                //? }
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BoolArgumentType.getBool(context, "value");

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
                                //? if > 26.3 {
                                .then(argument("value", BooleanArgument.bool())
                                //? } else {
//                                .then(argument("value", BoolArgumentType.bool())
                                //? }
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BoolArgumentType.getBool(context, "value");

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
                                //? if > 26.3 {
                                .then(argument("value", BooleanArgument.bool())
                                //? } else {
//                                .then(argument("value", BoolArgumentType.bool())
                                //? }
                                        .executes(context -> {
                                            for (ServerPlayer player : EntityArgument.getPlayers(context, "players")) {
                                                AcornData data = KEY.get(player);
                                                boolean value = BoolArgumentType.getBool(context, "value");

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
