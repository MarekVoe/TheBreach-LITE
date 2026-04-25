package dev.marekvoe.thebreach.commands.subcommands;

import dev.marekvoe.thebreach.TheBreachPlugin;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

public class TheBreachCreateSubCommand implements ITheBreachSubCommand {

    private final TheBreachPlugin plugin;

    public TheBreachCreateSubCommand(TheBreachPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public String getName() {
        return "create";
    }

    @Override
    public void execute(Player player, String[] args) {
        if (args.length < 2) {
            player.sendMessage(ChatColor.RED + "Usage: /thebreach create <map>");
            return;
        }

        String map = args[1].toLowerCase();
        boolean created = plugin.getMapService().create(map, player.getWorld().getName());

        if (!created) {
            player.sendMessage(ChatColor.RED + "This map already exists or map name is invalid.");
            return;
        }

        plugin.getMapService().loadAll();
        player.sendMessage(ChatColor.GREEN + "Map created !");
    }
}