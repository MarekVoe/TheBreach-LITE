package dev.marekvoe.thebreach.wizard;

import dev.marekvoe.thebreach.TheBreachPlugin;
import dev.marekvoe.thebreach.menu.WizardGUI;
import org.bukkit.Bukkit;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.ArrayList;
import java.util.List;

public class WizardManager {

    private final TheBreachPlugin plugin;
    private final List<Player> wizardPlayerList = new ArrayList<>();
    private WizardGUI wizardGUI;

    public WizardManager(TheBreachPlugin plugin) {
        this.plugin = plugin;
    }

    public void addPlayer(Player player, String mapName) {
        wizardPlayerList.add(player);
        this.wizardGUI = new WizardGUI(mapName, plugin);
        wizardGUI.open(player);
    }

    public void removePlayer(Player player) {
        wizardPlayerList.remove(player);
    }


    public TheBreachPlugin getPlugin() {
        return plugin;
    }
}
