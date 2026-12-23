package com.tudysmp.tudyping;

import com.tudysmp.tudyping.command.PingCommand;
import net.kyori.adventure.text.Component;
import net.kyori.adventure.text.format.NamedTextColor;
import org.bukkit.command.PluginCommand;
import org.bukkit.plugin.java.JavaPlugin;

public final class TudyPingPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        saveDefaultConfig();
        PluginCommand pingCommand = getCommand("ping");
        if (pingCommand != null) {
            pingCommand.setExecutor(new PingCommand());
        } else {
            getComponentLogger().warn(Component.text("ping komutu plugin.yml içinde bulunamadı!", NamedTextColor.RED));
        }

                new com.tudysmp.tudyping.util.UpdateChecker(this).checkAsync();
getComponentLogger().info(Component.text("TudyPing başarıyla yüklendi!", NamedTextColor.GREEN));
    }
}
