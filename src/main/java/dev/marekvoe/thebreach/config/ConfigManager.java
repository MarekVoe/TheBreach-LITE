package dev.marekvoe.thebreach.config;

import dev.marekvoe.thebreach.TheBreachPlugin;
import org.bukkit.configuration.file.FileConfiguration;
import org.bukkit.configuration.file.YamlConfiguration;

import java.io.File;
import java.io.IOException;

public class ConfigManager {

    private final TheBreachPlugin plugin;

    public ConfigManager(TheBreachPlugin plugin) {
        this.plugin = plugin;
    }

    private File messagesFile;
    private FileConfiguration messagesConfig;

    private File mapsFile;
    private FileConfiguration mapsConfig;

    public void load() {
        this.messagesFile = new File(plugin.getDataFolder(), "messages.yml");
        messagesConfig = YamlConfiguration.loadConfiguration(this.messagesFile);

        this.mapsFile = new File(plugin.getDataFolder(), "maps.yml");
        mapsConfig = YamlConfiguration.loadConfiguration(this.mapsFile);
    }

    public void saveConfigs() {
        try {
            this.mapsConfig.save(mapsFile);
            this.messagesConfig.save(messagesFile);
        } catch(IOException e) {
            e.printStackTrace();
        }
    }

    public FileConfiguration getMapsConfig() {
        return mapsConfig;
    }

    public FileConfiguration getMessagesConfig() {
        return messagesConfig;
    }
}
