package dev.marekvoe.thebreach.util;

import org.bukkit.Location;
import org.bukkit.World;

public class CuboidRegion {

    private final Location min;
    private final Location max;

    public CuboidRegion(Location a, Location b) {
        this.min = new Location(a.getWorld(),
                Math.min(a.getX(), b.getX()),
                Math.min(a.getY(), b.getY()),
                Math.min(a.getZ(), b.getZ()));

        this.max = new Location(a.getWorld(),
                Math.max(a.getX(), b.getX()),
                Math.max(a.getY(), b.getY()),
                Math.max(a.getZ(), b.getZ()));
    }

    public boolean contains(Location loc) {
        return loc.getWorld().equals(min.getWorld())
                && loc.getX() >= min.getX() && loc.getX() <= max.getX()
                && loc.getY() >= min.getY() && loc.getY() <= max.getY()
                && loc.getZ() >= min.getZ() && loc.getZ() <= max.getZ();
    }

    public World getWorld() {
        return min.getWorld();
    }
}