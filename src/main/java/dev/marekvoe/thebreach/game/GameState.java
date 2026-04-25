package dev.marekvoe.thebreach.game;

public enum GameState {
    LOBBY(true),
    GAME(false),
    END (false);

    private final boolean canJoin;

    GameState(boolean canJoin) {
        this.canJoin = canJoin;
    }

    public boolean canJoin() {
        return this.canJoin;
    }
}
