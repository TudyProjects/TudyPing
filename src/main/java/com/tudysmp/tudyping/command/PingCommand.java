package com.tudysmp.tudyping.command;

import com.tudysmp.tudyping.service.MessageService;
import net.kyori.adventure.text.minimessage.tag.resolver.Placeholder;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class PingCommand implements CommandExecutor {

    private final MessageService messageService;

    public PingCommand(MessageService messageService) {
        this.messageService = messageService;
    }

    @Override
    public boolean onCommand(
            @NotNull CommandSender sender,
            @NotNull Command command,
            @NotNull String label,
            @NotNull String[] args
    ) {
        if (!(sender instanceof Player player)) {
            messageService.send(sender, "only-players");
            return true;
        }

        int ping = player.getPing();
        messageService.send(player, "ping-self", Placeholder.unparsed("ping", String.valueOf(ping)));
        return true;
    }
}
