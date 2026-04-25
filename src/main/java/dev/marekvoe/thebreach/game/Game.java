package dev.marekvoe.thebreach.game;

import dev.marekvoe.thebreach.TheBreachPlugin;
import dev.marekvoe.thebreach.player.Team;
import dev.marekvoe.thebreach.player.TheBreachPlayer;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.entity.Player;

import java.util.ArrayList;
import java.util.List;

public class Game {

    private GameState gameState;
    private final GameMap gameMap;

    public Game(GameMap gameMap) {
        this.gameMap = gameMap;
    }

    public void start() {
        this.gameState = GameState.GAME;
        Bukkit.broadcastMessage(ChatColor.GREEN + "The game has started !");
        for (Player player : Bukkit.getOnlinePlayers()) {
            player.getInventory().clear();
            if (TheBreachPlayer.getPlayer(player).getTeam() == Team.ATTACKER) {
                player.teleport(gameMap.getAttackersSpawn());
                player.sendMessage(ChatColor.GREEN + "You are on the " + ChatColor.RED + "Attacker " + ChatColor.GREEN + "team !");
                giveItems(player, TheBreachPlayer.getPlayer(player).getKit());
            } else if (TheBreachPlayer.getPlayer(player).getTeam() == Team.DEFENDER) {
                player.teleport(gameMap.getDefendersSpawn());
                player.sendMessage(ChatColor.GREEN + "You are on the " + ChatColor.BLUE + "Defender " + ChatColor.GREEN + "team !");
                giveItems(player, TheBreachPlayer.getPlayer(player).getKit());
            } else {
                player.teleport(gameMap.getSpectatorSpawn());
                player.sendMessage(ChatColor.GRAY + "You have not joined a team, joining you to spectators");
                // TODO: ADD SPECTATOR ITEMS ETC.
            }
        }
    }

    private void giveItems(Player player, Kit kit) {
        // TODO: Give items according to player's selected kit and give him leather armor with color according to his team
        if (TheBreachPlayer.getPlayer(player).getTeam() == Team.ATTACKER) {

        } else if (TheBreachPlayer.getPlayer(player).getTeam() == Team.DEFENDER) {

        }
    }

    public void end() {

    }

    public GameState getGameState() {
        return this.gameState;
    }

    public GameMap getGameMap() {
        return gameMap;
    }
}
