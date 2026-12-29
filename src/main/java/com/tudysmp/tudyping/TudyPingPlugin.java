package com.tudysmp.tudyping;

import com.tudysmp.tudyping.command.PingCommand;
import com.tudysmp.tudyping.service.MessageService;
import com.tudysmp.tudyping.util.UpdateChecker;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class TudyPingPlugin extends JavaPlugin {

    private MessageService messageService;

    @Override
    public void onEnable() {
        saveDefaultConfig();
        getConfig().options().copyDefaults(true);
        saveConfig();

        this.messageService = new MessageService(this);

        PluginCommand pingCommand = getCommand("ping");
        if (pingCommand != null) {
            pingCommand.setExecutor(new PingCommand(messageService));
        }

        new UpdateChecker(this).checkAsync();
        getComponentLogger().info(Component.text("TudyPing enabled!", NamedTextColor.AQUA));
    }
}
