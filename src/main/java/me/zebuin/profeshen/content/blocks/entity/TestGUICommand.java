package me.zebuin.profeshen.content.blocks.entity;

import com.mojang.brigadier.Command;
import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.context.CommandContext;
import com.mojang.brigadier.exceptions.CommandSyntaxException;
import me.zebuin.profeshen.client.ProfessionSaveData;
import me.zebuin.profeshen.content.blocks.ProfessionBlockMenu;

import net.minecraft.commands.CommandSourceStack;
import net.minecraft.commands.Commands;
import net.minecraft.commands.arguments.EntityArgument;
import net.minecraft.network.chat.Component;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.MenuProvider;
import net.minecraft.world.SimpleMenuProvider;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.inventory.AbstractContainerMenu;

public class TestGUICommand {
    public static void register(CommandDispatcher<CommandSourceStack> dispatcher) {

        dispatcher.register(Commands.literal("testgui")
                .executes(context -> {
                    ServerPlayer player = context.getSource().getPlayer();
                    if (player != null) {
                        player.openMenu(new SimpleMenuProvider(
                                (id, inv, p) -> new ProfessionBlockMenu(id, inv),
                                Component.literal("")
                        ));
                    }
                    return Command.SINGLE_SUCCESS;
                })
        );


        dispatcher.register(Commands.literal("profession")
                .then(Commands.literal("check")
                        .executes(context -> checkSelf(context))
                        .then(Commands.argument("player", EntityArgument.player())
                                .executes(context -> checkOther(context))
                        )
                )
        );

        // 🔥 НОВАЯ КОМАНДА ДЛЯ ПРОВЕРКИ КОРОНЫ
        dispatcher.register(Commands.literal("crown")
                .then(Commands.literal("check")
                        .executes(context -> checkCrownSelf(context))
                        .then(Commands.argument("player", EntityArgument.player())
                                .executes(context -> checkCrownOther(context))
                        )
                )
        );
    }


    private static int checkOther(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer target = EntityArgument.getPlayer(context, "player");
        ServerPlayer sender = context.getSource().getPlayerOrException();

        ProfessionSaveData data = ProfessionDataManager.get(target.serverLevel());
        String profession = data.getPlayerProfession(target.getUUID());

        sender.sendSystemMessage(Component.literal("Профессия игрока " + target.getScoreboardName() + ": " + profession));

        return Command.SINGLE_SUCCESS;

    }
    private static int checkSelf(CommandContext<CommandSourceStack> context) {
        ServerPlayer player = context.getSource().getPlayer();
        if (player != null) {

            ProfessionSaveData data = ProfessionDataManager.get(player.level());
            String profession = data.getPlayerProfession(player.getUUID());

            player.sendSystemMessage(Component.literal("Твоя профессия: " + profession));
        }
        return Command.SINGLE_SUCCESS;
    }

    // 🔥 НОВЫЕ МЕТОДЫ ДЛЯ ПРОВЕРКИ КОРОНЫ
    private static int checkCrownOther(CommandContext<CommandSourceStack> context) throws CommandSyntaxException {
        ServerPlayer target = EntityArgument.getPlayer(context, "player");
        ServerPlayer sender = context.getSource().getPlayerOrException();

        // Проверяем статус короля
        boolean isWearingCrown = CrownChecker.isWearingCrown(target);
        boolean hasKingStatus = CrownChecker.isKing(target);

        sender.sendSystemMessage(Component.literal("♔ Статус игрока " + target.getScoreboardName() + ":"));
        sender.sendSystemMessage(Component.literal("  Корона на голове: " + (isWearingCrown ? "✅ Да" : "❌ Нет")));
        sender.sendSystemMessage(Component.literal("  Статус короля: " + (hasKingStatus ? "👑 Да" : "❌ Нет")));

        return Command.SINGLE_SUCCESS;
    }

    private static int checkCrownSelf(CommandContext<CommandSourceStack> context) {
        ServerPlayer player = context.getSource().getPlayer();
        if (player != null) {
            // Проверяем статус короля
            boolean isWearingCrown = CrownChecker.isWearingCrown(player);
            boolean hasKingStatus = CrownChecker.isKing(player);

            player.sendSystemMessage(Component.literal("♔ Твой королевский статус:"));
            player.sendSystemMessage(Component.literal("  Корона на голове: " + (isWearingCrown ? "✅ Да" : "❌ Нет")));
            player.sendSystemMessage(Component.literal("  Статус короля: " + (hasKingStatus ? "👑 Да" : "❌ Нет")));
        }
        return Command.SINGLE_SUCCESS;
    }
}