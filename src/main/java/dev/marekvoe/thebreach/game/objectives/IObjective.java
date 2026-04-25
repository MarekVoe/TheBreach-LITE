package dev.marekvoe.thebreach.game.objectives;

public interface IObjective {

    void start();

    void tick();

    void complete();

    void fail();

    ObjectiveState getState();

    String getId();

    String getName();

    double getProgress();

    double getMaxProgress();

    boolean isCompleted();

    boolean isActive();
}