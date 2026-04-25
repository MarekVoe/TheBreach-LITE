package dev.marekvoe.thebreach.game.objectives;

import dev.marekvoe.thebreach.player.Team;

public abstract class Objective implements IObjective {

    protected final String id;
    protected final String name;

    protected ObjectiveState state = ObjectiveState.WAITING;

    protected double progress = 0;
    protected double maxProgress = 100;

    protected String attackerDescription;
    protected String defenderDescription;

    public Objective(String id, String name) {
        this.id = id;
        this.name = name;
    }


    @Override
    public void start() {
        state = ObjectiveState.ACTIVE;
    }

    @Override
    public void complete() {
        state = ObjectiveState.COMPLETED;
    }

    @Override
    public void fail() {
        state = ObjectiveState.FAILED;
    }


    @Override
    public ObjectiveState getState() {
        return state;
    }

    @Override
    public boolean isCompleted() {
        return state == ObjectiveState.COMPLETED;
    }

    @Override
    public boolean isActive() {
        return state == ObjectiveState.ACTIVE;
    }


    @Override
    public String getId() {
        return id;
    }

    @Override
    public String getName() {
        return name;
    }

    @Override
    public double getProgress() {
        return progress;
    }

    @Override
    public double getMaxProgress() {
        return maxProgress;
    }

    public String getDescription(Team team) {
        return team == Team.ATTACKER ? attackerDescription : defenderDescription;
    }

    @Override
    public abstract void tick();
}