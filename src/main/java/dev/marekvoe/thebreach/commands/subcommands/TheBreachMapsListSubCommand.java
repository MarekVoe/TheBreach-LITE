package dev.marekvoe.thebreach.commands.subcommands;

import dev.marekvoe.thebreach.TheBreachPlugin;
import dev.marekvoe.thebreach.game.GameMap;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

public class TheBreachMapsListSubCommand implements ITheBreachSubCommand {

    private final TheBreachPlugin plugin;

    public TheBreachMapsListSubCommand(TheBreachPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public String getName() {
        return "maps";
    }

    @Override
    public void execute(Player player, String[] args) {
        if (args.length < 2 || !args[1].equalsIgnoreCase("list")) {
            player.sendMessage(ChatColor.RED + "Usage: /thebreach maps list");
            return;
        }

        if (plugin.getMapService().getAll().isEmpty()) {
            player.sendMessage(ChatColor.RED + "No maps loaded.");
            return;
        }

        StringBuilder sb = new StringBuilder(ChatColor.GREEN + "Loaded maps:");
        for (GameMap map : plugin.getMapService().getAll()) {
            sb.append("\n").append(ChatColor.GRAY).append("- ").append(map.getName());
        }
        player.sendMessage(sb.toString());
    }
}