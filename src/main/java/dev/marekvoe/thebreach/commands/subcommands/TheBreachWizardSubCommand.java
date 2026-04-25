package dev.marekvoe.thebreach.commands.subcommands;

import dev.marekvoe.thebreach.TheBreachPlugin;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

public class TheBreachWizardSubCommand implements ITheBreachSubCommand {

    private final TheBreachPlugin plugin;

    public TheBreachWizardSubCommand(TheBreachPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public String getName() {
        return "wizard";
    }

    @Override
    public void execute(Player player, String[] args) {
        if (args.length < 2) {
            player.sendMessage(ChatColor.RED + "Usage: /thebreach wizard <map>");
            return;
        }

        if (plugin.getGameManager().isGameRunning()) {
            player.sendMessage(ChatColor.RED + "Cannot start wizard setup while a game is running !");
            return;
        }

        String map = args[1].toLowerCase();
        if (plugin.getMapService().exists(map)) {
            plugin.getWizardManager().addPlayer(player, map);
            player.sendMessage(ChatColor.GREEN + "Starting up wizard setup for " + map);
        } else {
            player.sendMessage(ChatColor.RED + "Map not found !");
        }
    }
}