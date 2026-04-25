package dev.marekvoe.thebreach.menu;

import dev.marekvoe.thebreach.TheBreachPlugin;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class WizardGUI extends TheBreachGUI {

    private final TheBreachPlugin plugin;

    public WizardGUI(String mapName, TheBreachPlugin plugin) {
        super(9, mapName);
        this.plugin = plugin;

        setSpawnSlot(0, mapName, "attackerSpawn", "Set Attacker Spawn");
        setSpawnSlot(1, mapName, "defenderSpawn", "Set Defender Spawn");
        setSpawnSlot(2, mapName, "lobbySpawn", "Set Lobby Spawn");
        setSpawnSlot(3, mapName, "spectatorSpawn", "Set Spectator Spawn");
    }

    private ItemStack createSpawnItem(String mapName, String key, String title) {

        FileConfiguration cfg = plugin.getConfigManager().getMapsConfig();

        String path = "maps." + mapName.toLowerCase() + "." + key;

        boolean isSet = cfg.contains(path);

        Material material = isSet
                ? Material.GREEN_TERRACOTTA
                : Material.RED_TERRACOTTA;

        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();

        if (meta == null) return item;

        meta.setDisplayName(ChatColor.RED + title);

        List<String> lore = new ArrayList<>();

        if (isSet) {

            lore.add(ChatColor.GREEN + "Status: Set");
            lore.add(ChatColor.GRAY + "World: " + cfg.getString(path + ".world"));
            lore.add(ChatColor.GRAY + "X: " + cfg.getDouble(path + ".x"));
            lore.add(ChatColor.GRAY + "Y: " + cfg.getDouble(path + ".y"));
            lore.add(ChatColor.GRAY + "Z: " + cfg.getDouble(path + ".z"));
            lore.add("");
            lore.add(ChatColor.YELLOW + "Click to overwrite");

        } else {

            lore.add(ChatColor.RED + "Status: Not set");
            lore.add("");
            lore.add(ChatColor.YELLOW + "Click to set");
        }

        meta.setLore(lore);
        item.setItemMeta(meta);

        return item;
    }

    private void saveLocation(String path, Location loc) {

        FileConfiguration cfg = plugin.getConfigManager().getMapsConfig();

        cfg.set(path + ".world", Objects.requireNonNull(loc.getWorld()).getName());
        cfg.set(path + ".x", loc.getX());
        cfg.set(path + ".y", loc.getY());
        cfg.set(path + ".z", loc.getZ());
        cfg.set(path + ".yaw", loc.getYaw());
        cfg.set(path + ".pitch", loc.getPitch());

        plugin.getConfigManager().saveConfigs();
    }

    private void setSpawnSlot(int slot, String map, String key, String title) {

        setItem(slot, createSpawnItem(map, key, title), player -> {

            saveLocation("maps." + map + "." + key, player.getLocation());

            player.sendMessage(ChatColor.GREEN + title + " set!");

            player.openInventory(new WizardGUI(map, plugin).getInventory());
        });
    }
}
