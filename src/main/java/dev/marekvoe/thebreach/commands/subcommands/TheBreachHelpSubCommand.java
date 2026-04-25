package dev.marekvoe.thebreach.commands.subcommands;

import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

public class TheBreachHelpSubCommand implements ITheBreachSubCommand {


    @Override
    public String getName() {
        return "help";
    }

    @Override
    public void execute(Player player, String[] args) {
        player.sendMessage(ChatColor.GOLD + "----- TheBreach Help -----");
        player.sendMessage(ChatColor.YELLOW + "/thebreach help " + ChatColor.GRAY + "- Show this help");
        player.sendMessage(ChatColor.YELLOW + "/thebreach admin " + ChatColor.GRAY + "- Admin test command");
        player.sendMessage(ChatColor.YELLOW + "/thebreach reload " + ChatColor.GRAY + "- Reload configs");
        player.sendMessage(ChatColor.YELLOW + "/thebreach start " + ChatColor.GRAY + "- Start game with random loaded map");
        player.sendMessage(ChatColor.YELLOW + "/thebreach wizard <map> " + ChatColor.GRAY + "- Start setup wizard for map");
        player.sendMessage(ChatColor.YELLOW + "/thebreach create <map> " + ChatColor.GRAY + "- Create map entry in maps.yml");
        player.sendMessage(ChatColor.YELLOW + "/thebreach maps list " + ChatColor.GRAY + "- List loaded maps");
    }
}
