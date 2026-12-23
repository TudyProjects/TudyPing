package com.tudysmp.tudyping.command;

import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jetbrains.annotations.NotNull;

public final class PingCommand implements CommandExecutor {

    @Override
    public boolean onCommand(
            @NotNull CommandSender sender,
            @NotNull Command command,
            @NotNull String label,
            @NotNull String[] args
    ) {
        if (!(sender instanceof Player player)) {
            sender.sendMessage(
                    Component.text("Bu komut sadece oyuncular tarafından kullanılabilir.", NamedTextColor.GRAY)
            );
            return true;
        }

        int ping = player.getPing();
        Component message = Component.text("Ping değerin: ", NamedTextColor.GRAY)
                .append(Component.text(ping + " ms", NamedTextColor.AQUA));

        player.sendMessage(message);
        return true;
    }
}
