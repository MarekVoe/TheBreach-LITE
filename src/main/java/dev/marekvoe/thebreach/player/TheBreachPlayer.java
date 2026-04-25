package dev.marekvoe.thebreach.player;

import dev.marekvoe.thebreach.game.Kit;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class TheBreachPlayer {

    private static final Map<UUID, TheBreachPlayer> metaTable = new HashMap<>();

    private Team team;
    private boolean alive;
    private Kit kit;

    public TheBreachPlayer() {
        this.team = Team.NONE;
        this.kit = Kit.WARRIOR;
        this.alive = false;
    }

    public static TheBreachPlayer getPlayer(Player player) {
        return getPlayer(player.getUniqueId());
    }

    public static TheBreachPlayer getPlayer(UUID uuid) {
        return metaTable.computeIfAbsent(uuid, ignored -> new TheBreachPlayer());
    }

    public static void reset() {
        metaTable.clear();
    }

    public Team getTeam() {
        return this.team;
    }

    public Kit getKit() {
        return this.kit;
    }

    public void setKit(Kit kit) {
        if (kit != null) {
            this.kit = kit;
        }
    }

    public void setTeam(Team team) {
        this.team = (team != null) ? team : Team.NONE;
    }

    public boolean isAlive() {
        return this.alive;
    }

    public void setAlive(boolean alive) {
        this.alive = alive;
    }
}