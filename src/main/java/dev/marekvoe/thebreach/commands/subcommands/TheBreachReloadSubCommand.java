package dev.marekvoe.thebreach.commands.subcommands;

import dev.marekvoe.thebreach.TheBreachPlugin;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

public class TheBreachReloadSubCommand implements ITheBreachSubCommand {

    private final TheBreachPlugin plugin;

    public TheBreachReloadSubCommand(TheBreachPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public String getName() {
        return "reload";
    }

    @Override
    public void execute(Player player, String[] args) {
        plugin.reloadConfig();
        plugin.getConfigManager().load();
        plugin.getMapService().loadAll();
        player.sendMessage(ChatColor.GREEN + "The Breach config files reloaded");
    }
}