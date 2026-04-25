package dev.marekvoe.thebreach.menu;

import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.inventory.InventoryClickEvent;
import org.bukkit.event.inventory.InventoryCloseEvent;

import java.util.UUID;

public class TheBreachGUIListener implements Listener {

    @EventHandler
    public void onClick(InventoryClickEvent event) {
        if (!(event.getWhoClicked() instanceof Player)) {
            return;
        }

        Player player = (Player) event.getWhoClicked();
        UUID playerUUID = player.getUniqueId();

        UUID inventoryUUID = TheBreachGUI.openInventories.get(playerUUID);
        if (inventoryUUID == null) {
            return;
        }

        event.setCancelled(true);

        TheBreachGUI gui = TheBreachGUI.getInventoriesByUUID().get(inventoryUUID);
        if (gui == null) {
            TheBreachGUI.openInventories.remove(playerUUID);
            return;
        }

        TheBreachGUI.TheBreachGUIAction action = gui.getActions().get(event.getSlot());
        if (action != null) {
            action.click(player);
        }
    }

    @EventHandler
    public void onClose(InventoryCloseEvent event) {
        Player player = (Player) event.getPlayer();
        UUID playerUUID = player.getUniqueId();
        TheBreachGUI.openInventories.remove(playerUUID);
    }
}