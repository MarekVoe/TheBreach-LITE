package dev.marekvoe.thebreach.listeners;

import dev.marekvoe.thebreach.game.GameManager;
import dev.marekvoe.thebreach.menu.TeamSelectorGUI;
import dev.marekvoe.thebreach.menu.TheBreachGUI;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.Listener;
import org.bukkit.event.player.PlayerDropItemEvent;
import org.bukkit.event.player.PlayerInteractEvent;
import org.bukkit.event.player.PlayerJoinEvent;
import org.bukkit.event.player.PlayerQuitEvent;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.Objects;

public class PlayerListener implements Listener {

    private final GameManager gameManager;

    public PlayerListener(GameManager gameManager) {
        this.gameManager = gameManager;
    }

    @EventHandler
    public void onPlayerJoin(PlayerJoinEvent e) {
        Player player = e.getPlayer();
        if (this.gameManager.getGame() == null) {
            player.getInventory().clear();
            ItemStack teamSelector = new ItemStack(Material.WHITE_BANNER);
            ItemMeta meta = teamSelector.getItemMeta();
            assert meta != null;
            meta.setDisplayName("Team Selector");
            teamSelector.setItemMeta(meta);

            player.getInventory().addItem(teamSelector);

            ItemStack kitSelector = new ItemStack(Material.FEATHER);
            meta = kitSelector.getItemMeta();
            assert meta != null;
            meta.setDisplayName("Kit Selector");
            kitSelector.setItemMeta(meta);

            player.getInventory().addItem(kitSelector);

        }
        // TODO: Send message from config file messages.yml
        e.setJoinMessage(ChatColor.GREEN + player.getName() + " has joined the game !");
    }

    @EventHandler
    public void onPlayerQuit(PlayerQuitEvent e) {
        Player player = e.getPlayer();
        e.setQuitMessage(ChatColor.RED + player.getName() + " has left the game !");
        TheBreachGUI.openInventories.remove(player.getUniqueId());
    }

    @EventHandler
    public void onItemDrop(PlayerDropItemEvent event) {
        event.setCancelled(gameManager.getGame() == null);
    }

    @EventHandler
    public void onRightClickItem(PlayerInteractEvent event) {
        Player player = event.getPlayer();
        if (gameManager.getGame() == null) {
            if (event.getItem() != null && Objects.requireNonNull(event.getItem().getItemMeta()).getDisplayName().equalsIgnoreCase("Team Selector")) {
                new TeamSelectorGUI(9, "Team Selector").open(player);
            } else if (event.getItem() != null && Objects.requireNonNull(event.getItem().getItemMeta()).getDisplayName().equalsIgnoreCase("Kit Selector")) {
                // TODO: open kit selector GUI
            }
        }
    }
}
