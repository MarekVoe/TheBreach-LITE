package dev.marekvoe.thebreach.game;

import dev.marekvoe.thebreach.TheBreachPlugin;

public class GameManager {

    private final TheBreachPlugin plugin;
    private Game game;

    public GameManager(TheBreachPlugin plugin) {
        this.plugin = plugin;
    }

    public Game getGame() {
        return this.game;
    }

    public void setGame(Game game) {
        this.game = game;
    }

    public boolean isGameRunning() {
        return this.game != null;
    }

    public void clearGame() {
        this.game = null;
    }

    public TheBreachPlugin getPlugin() {
        return this.plugin;
    }
}