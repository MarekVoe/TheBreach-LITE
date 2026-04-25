package dev.marekvoe.thebreach.game.objectives;

import dev.marekvoe.thebreach.util.CuboidRegion;

public class ObjectiveDefinition {

    private String type;
    private String id;
    private CuboidRegion region;

    public ObjectiveDefinition(String type, String id, CuboidRegion region) {
        this.type = type;
        this.id = id;
        this.region = region;
    }

    public String getType() { return type; }
    public String getId() { return id; }
    public CuboidRegion getRegion() { return region; }
}