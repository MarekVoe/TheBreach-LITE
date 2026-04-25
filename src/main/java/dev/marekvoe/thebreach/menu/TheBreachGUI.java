package dev.marekvoe.thebreach.menu;

import org.bukkit.Bukkit;
import org.bukkit.entity.Player;
import org.bukkit.inventory.Inventory;
import org.bukkit.inventory.ItemStack;

import java.util.HashMap;
import java.util.UUID;

public abstract class TheBreachGUI {

    public static HashMap<UUID, TheBreachGUI> inventoriesByUUID = new HashMap<UUID, TheBreachGUI>();
    public static HashMap<UUID, UUID> openInventories = new HashMap<UUID, UUID>();

    private Inventory inventory;
    private UUID uuid;
    private HashMap<Integer, TheBreachGUIAction> actions;

    public TheBreachGUI(int invSize, String invName) {
        uuid = UUID.randomUUID();
        this.inventory = Bukkit.createInventory(null, invSize, invName);
        this.actions = new HashMap<>();
        inventoriesByUUID.put(getUUID(), this);
    }

    public Inventory getInventory() {
        return this.inventory;
    }

    public interface TheBreachGUIAction {
        void click(Player player);
    }

    public void setItem(int slot, ItemStack stack, TheBreachGUIAction action) {
        this.inventory.setItem(slot, stack);
        if (action != null) {
            actions.put(slot, action);
        }
    }

    public void setItem(int slot, ItemStack stack) {
        setItem(slot, stack, null);
    }

    public void open(Player player) {
        player.openInventory(this.inventory);
        openInventories.put(player.getUniqueId(), getUUID());
    }

    public UUID getUUID() {
        return this.uuid;
    }

    public HashMap<Integer, TheBreachGUIAction> getActions() {
        return actions;
    }

    public static HashMap<UUID, TheBreachGUI> getInventoriesByUUID() {
        return inventoriesByUUID;
    }

    public static HashMap<UUID, UUID> getOpenInventories() {
        return openInventories;
    }
}
