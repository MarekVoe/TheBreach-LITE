package dev.marekvoe.thebreach.game;

import org.bukkit.Location;

public class GameMap {

    private final String worldName;
    private final String name;
    private final Location attackersSpawn;
    private final Location defendersSpawn;
    private final Location lobbySpawn;
    private final Location spectatorSpawn;
    private final int minPlayers;
    private final int maxPlayers;

    public GameMap(
            String name,
            String worldName,
            Location attackersSpawn,
            Location defendersSpawn,
            Location lobbySpawn,
            Location spectatorSpawn,
            int minPlayers,
            int maxPlayers
    ) {
        this.name = name;
        this.worldName = worldName;
        this.attackersSpawn = attackersSpawn;
        this.defendersSpawn = defendersSpawn;
        this.lobbySpawn = lobbySpawn;
        this.spectatorSpawn = spectatorSpawn;
        this.minPlayers = minPlayers;
        this.maxPlayers = maxPlayers;
    }

    public String getWorldName() {
        return worldName;
    }

    public Location getAttackersSpawn() {
        return attackersSpawn;
    }

    public Location getDefendersSpawn() {
        return defendersSpawn;
    }

    public Location getLobbySpawn() {
        return lobbySpawn;
    }

    public Location getSpectatorSpawn() {
        return spectatorSpawn;
    }

    public String getName() {
        return this.name;
    }

    public int getMinPlayers() {
        return minPlayers;
    }

    public int getMaxPlayers() {
        return maxPlayers;
    }
}