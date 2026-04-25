package dev.marekvoe.thebreach.commands.subcommands;

import dev.marekvoe.thebreach.TheBreachPlugin;
import dev.marekvoe.thebreach.game.Game;
import dev.marekvoe.thebreach.game.GameMap;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

import java.util.Optional;

public class TheBreachStartSubCommand implements ITheBreachSubCommand {

    private final TheBreachPlugin plugin;

    public TheBreachStartSubCommand(TheBreachPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public String getName() {
        return "start";
    }

    @Override
    public void execute(Player player, String[] args) {
        if (plugin.getGameManager().isGameRunning()) {
            player.sendMessage(ChatColor.RED + "Game is already running !");
            return;
        }

        Optional<GameMap> randomMap = plugin.getMapService().getRandomMap();
        if (randomMap.isEmpty()) {
            player.sendMessage(ChatColor.RED + "No valid maps are loaded. Create/setup map first.");
            return;
        }

        GameMap selectedMap = randomMap.get();
        plugin.getGameManager().setGame(new Game(selectedMap));

        Bukkit.broadcastMessage(ChatColor.GREEN + "Map selected: " + selectedMap.getName());
        plugin.getGameManager().getGame().start();
    }
}