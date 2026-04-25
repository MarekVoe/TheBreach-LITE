package dev.marekvoe.thebreach.commands.subcommands;

import org.bukkit.entity.Player;

public interface ITheBreachSubCommand {
    String getName();
    void execute(Player player, String[] args);
}