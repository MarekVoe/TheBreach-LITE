package dev.marekvoe.thebreach;

import dev.marekvoe.thebreach.commands.PluginCommand;
import dev.marekvoe.thebreach.config.ConfigManager;
import dev.marekvoe.thebreach.game.GameManager;
import dev.marekvoe.thebreach.game.MapService;
import dev.marekvoe.thebreach.menu.TheBreachGUI;
import dev.marekvoe.thebreach.menu.TheBreachGUIListener;
import dev.marekvoe.thebreach.player.TheBreachPlayer;
import dev.marekvoe.thebreach.web.WebServer;
import dev.marekvoe.thebreach.wizard.WizardManager;
import org.bukkit.event.Listener;
import org.bukkit.plugin.java.JavaPlugin;
import org.reflections.Reflections;

import java.lang.reflect.InvocationTargetException;
import java.util.Objects;

public class TheBreachPlugin extends JavaPlugin {

    private GameManager gameManager;
    private ConfigManager configManager;
    private WizardManager wizardManager;
    private WebServer webServer;
    private MapService mapService;

    @Override
    public void onEnable() {
        try {
            saveDefaultConfig();
            saveResource("messages.yml", false);
            saveResource("maps.yml", false);

            this.configManager = new ConfigManager(this);
            this.configManager.load();

            this.mapService = new MapService(this);
            this.mapService.loadAll();

            this.gameManager = new GameManager(this);
            this.wizardManager = new WizardManager(this);

            this.webServer = new WebServer(this);

            registerListeners();
            registerCommands();

            getLogger().info("TheBreach plugin enabled successfully!");
        } catch (Exception e) {
            getLogger().severe("Failed to enable TheBreach plugin: " + e.getMessage());
            e.printStackTrace();
            getServer().getPluginManager().disablePlugin(this);
        }
    }

    @Override
    public void onDisable() {
        TheBreachGUI.getOpenInventories().clear();
        TheBreachGUI.getInventoriesByUUID().clear();
        TheBreachPlayer.reset();

        if (this.webServer != null) {
            this.webServer.stop();
            this.webServer = null;
        }

        getLogger().info("TheBreach plugin disabled successfully!");
    }

    private void registerCommands() {
        Reflections reflections = new Reflections("dev.marekvoe.thebreach.commands");
        for (Class<? extends PluginCommand> clazz : reflections.getSubTypesOf(PluginCommand.class)) {
            try {
                PluginCommand pluginCommand = clazz.getDeclaredConstructor(TheBreachPlugin.class).newInstance(this);
                Objects.requireNonNull(
                        getCommand(pluginCommand.getCommandInfo().name()),
                        "Missing command in plugin.yml: " + pluginCommand.getCommandInfo().name()
                ).setExecutor(pluginCommand);

                getLogger().info("Registered command executor: " + clazz.getSimpleName());
            } catch (NoSuchMethodException | InstantiationException | IllegalAccessException | InvocationTargetException ex) {
                getLogger().severe("Failed to register command class " + clazz.getName() + ": " + ex.getMessage());
                ex.printStackTrace();
            }
        }
    }

    private void registerListeners() {
        getServer().getPluginManager().registerEvents(new TheBreachGUIListener(), this);

        Reflections reflections = new Reflections("dev.marekvoe.thebreach.listeners");
        for (Class<?> clazz : reflections.getSubTypesOf(Listener.class)) {
            try {
                Listener listener = (Listener) clazz.getDeclaredConstructor(GameManager.class).newInstance(this.gameManager);
                getServer().getPluginManager().registerEvents(listener, this);
                getLogger().info("Registered listener: " + clazz.getSimpleName());
            } catch (NoSuchMethodException ex) {
                getLogger().warning("Skipping listener " + clazz.getName() + " (missing constructor(GameManager)).");
            } catch (InstantiationException | IllegalAccessException | InvocationTargetException ex) {
                getLogger().severe("Failed to register listener " + clazz.getName() + ": " + ex.getMessage());
                ex.printStackTrace();
            }
        }
    }

    public ConfigManager getConfigManager() {
        return this.configManager;
    }

    public WizardManager getWizardManager() {
        return wizardManager;
    }

    public GameManager getGameManager() {
        return gameManager;
    }

    public MapService getMapService() {
        return mapService;
    }
}