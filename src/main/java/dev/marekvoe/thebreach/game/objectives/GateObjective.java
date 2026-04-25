package dev.marekvoe.thebreach.game.objectives;

import dev.marekvoe.thebreach.util.CuboidRegion;
import org.bukkit.entity.Player;

public class GateObjective extends Objective {

    private final CuboidRegion region;

    public GateObjective(String id, String name, CuboidRegion region) {
        super(id, name);
        this.region = region;
    }

    @Override
    public void tick() {

        if (state != ObjectiveState.ACTIVE) return;

        // TODO: damage logic
        for (Player player : region.getWorld().getPlayers()) {

            if (region.contains(player.getLocation())) {
                damage(1);
            }
        }
    }

    private void damage(double amount) {
        progress += amount;

        if (progress >= maxProgress) {
            complete();
        }
    }
}