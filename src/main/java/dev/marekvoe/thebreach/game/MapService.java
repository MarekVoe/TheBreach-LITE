package dev.marekvoe.thebreach.game;

import dev.marekvoe.thebreach.TheBreachPlugin;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.configuration.ConfigurationSection;
import org.bukkit.configuration.file.FileConfiguration;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;

public class MapService {

    private final TheBreachPlugin plugin;
    private final Map<String, GameMap> mapsById = new LinkedHashMap<>();
    private final Random random = new Random();

    public MapService(TheBreachPlugin plugin) {
        this.plugin = plugin;
    }

    public void loadAll() {
        mapsById.clear();

        FileConfiguration cfg = plugin.getConfigManager().getMapsConfig();
        ConfigurationSection mapsSection = cfg.getConfigurationSection("maps");

        if (mapsSection == null) {
            plugin.getLogger().warning("No maps section found in maps.yml");
            return;
        }

        for (String mapIdRaw : mapsSection.getKeys(false)) {
            String mapId = mapIdRaw.toLowerCase();
            String path = "maps." + mapId;

            List<String> errors = validateDefinition(cfg, mapId);
            if (!errors.isEmpty()) {
                plugin.getLogger().warning("Skipping map '" + mapId + "' due to validation errors:");
                for (String err : errors) {
                    plugin.getLogger().warning(" - " + err);
                }
                continue;
            }

            String displayName = cfg.getString(path + ".displayName", mapId);
            int minPlayers = cfg.getInt(path + ".minPlayers");
            int maxPlayers = cfg.getInt(path + ".maxPlayers");
            String worldName = cfg.getString(path + ".world");

            World world = Bukkit.getWorld(worldName);
            if (world == null) {
                plugin.getLogger().warning("Skipping map '" + mapId + "': world '" + worldName + "' is not loaded.");
                continue;
            }

            Location attackerSpawn = readLocation(cfg, path + ".attackerSpawn", world);
            Location defenderSpawn = readLocation(cfg, path + ".defenderSpawn", world);
            Location lobbySpawn = readLocation(cfg, path + ".lobbySpawn", world);
            Location spectatorSpawn = readLocation(cfg, path + ".spectatorSpawn", world);

            GameMap map = new GameMap(
                    displayName,
                    worldName,
                    attackerSpawn,
                    defenderSpawn,
                    lobbySpawn,
                    spectatorSpawn,
                    minPlayers,
                    maxPlayers
            );

            mapsById.put(mapId, map);
            plugin.getLogger().info("Loaded map: " + mapId);
        }
    }

    public Collection<GameMap> getAll() {
        return Collections.unmodifiableCollection(mapsById.values());
    }

    public Optional<GameMap> getById(String mapId) {
        if (mapId == null) return Optional.empty();
        return Optional.ofNullable(mapsById.get(mapId.toLowerCase()));
    }

    public boolean exists(String mapId) {
        if (mapId == null) return false;
        return mapsById.containsKey(mapId.toLowerCase());
    }

    public Optional<GameMap> getRandomMap() {
        if (mapsById.isEmpty()) {
            return Optional.empty();
        }
        List<GameMap> values = new ArrayList<>(mapsById.values());
        return Optional.of(values.get(random.nextInt(values.size())));
    }

    public boolean create(String mapId, String worldName) {
        if (mapId == null || mapId.isBlank()) return false;

        String id = mapId.toLowerCase();
        if (exists(id)) return false;

        FileConfiguration cfg = plugin.getConfigManager().getMapsConfig();
        String path = "maps." + id;

        cfg.set(path + ".displayName", id);
        cfg.set(path + ".world", worldName);
        cfg.set(path + ".attackerSpawn", null);
        cfg.set(path + ".defenderSpawn", null);
        cfg.set(path + ".lobbySpawn", null);
        cfg.set(path + ".spectatorSpawn", null);
        cfg.set(path + ".minPlayers", 2);
        cfg.set(path + ".maxPlayers", 16);

        plugin.getConfigManager().saveConfigs();
        return true;
    }

    public List<String> validate(String mapId) {
        if (mapId == null || mapId.isBlank()) {
            return List.of("Map id is empty.");
        }
        FileConfiguration cfg = plugin.getConfigManager().getMapsConfig();
        return validateDefinition(cfg, mapId.toLowerCase());
    }

    private List<String> validateDefinition(FileConfiguration cfg, String mapId) {
        List<String> errors = new ArrayList<>();
        String path = "maps." + mapId;

        if (!cfg.contains(path)) {
            errors.add("Map section does not exist: " + path);
            return errors;
        }

        String worldName = cfg.getString(path + ".world");
        if (worldName == null || worldName.isBlank()) {
            errors.add("Missing world.");
        }

        int minPlayers = cfg.getInt(path + ".minPlayers");
        int maxPlayers = cfg.getInt(path + ".maxPlayers");
        if (minPlayers <= 0) {
            errors.add("minPlayers must be > 0.");
        }
        if (maxPlayers <= 0) {
            errors.add("maxPlayers must be > 0.");
        }
        if (minPlayers > maxPlayers) {
            errors.add("minPlayers cannot be greater than maxPlayers.");
        }

        validateSpawn(cfg, path + ".attackerSpawn", "attackerSpawn", errors);
        validateSpawn(cfg, path + ".defenderSpawn", "defenderSpawn", errors);
        validateSpawn(cfg, path + ".lobbySpawn", "lobbySpawn", errors);
        validateSpawn(cfg, path + ".spectatorSpawn", "spectatorSpawn", errors);

        return errors;
    }

    private void validateSpawn(FileConfiguration cfg, String spawnPath, String spawnName, List<String> errors) {
        if (!cfg.contains(spawnPath)) {
            errors.add("Missing " + spawnName + ".");
            return;
        }
        if (!cfg.contains(spawnPath + ".x")
                || !cfg.contains(spawnPath + ".y")
                || !cfg.contains(spawnPath + ".z")
                || !cfg.contains(spawnPath + ".yaw")
                || !cfg.contains(spawnPath + ".pitch")) {
            errors.add("Incomplete " + spawnName + " coordinates.");
        }
    }

    private Location readLocation(FileConfiguration cfg, String path, World world) {
        return new Location(
                world,
                cfg.getDouble(path + ".x"),
                cfg.getDouble(path + ".y"),
                cfg.getDouble(path + ".z"),
                (float) cfg.getDouble(path + ".yaw"),
                (float) cfg.getDouble(path + ".pitch")
        );
    }
}