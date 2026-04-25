package dev.marekvoe.thebreach.menu;

import dev.marekvoe.thebreach.player.Team;
import dev.marekvoe.thebreach.player.TheBreachPlayer;
import org.bukkit.Bukkit;
import org.bukkit.ChatColor;
import org.bukkit.Material;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.bukkit.inventory.meta.ItemMeta;

import java.util.ArrayList;
import java.util.List;

public class TeamSelectorGUI extends TheBreachGUI {

    public TeamSelectorGUI(int invSize, String invName) {
        super(9, "Team Selector");

        setItem(0, createTeamItem(Material.RED_BANNER, ChatColor.RED + "Attackers", Team.ATTACKER), player -> {
            TheBreachPlayer.getPlayer(player).setTeam(Team.ATTACKER);
            player.sendMessage(ChatColor.GREEN + "You have joined team ATTACKERS");
            player.closeInventory();

            ItemStack slot0 = player.getInventory().getItem(0);
            if (slot0 != null) {
                slot0.setType(Material.RED_BANNER);
            }
        });

        setItem(1, createTeamItem(Material.BLUE_BANNER, ChatColor.BLUE + "Defenders", Team.DEFENDER), player -> {
            TheBreachPlayer.getPlayer(player).setTeam(Team.DEFENDER);
            player.sendMessage(ChatColor.GREEN + "You have joined team DEFENDERS");
            player.closeInventory();

            ItemStack slot0 = player.getInventory().getItem(0);
            if (slot0 != null) {
                slot0.setType(Material.BLUE_BANNER);
            }
        });
    }

    private ItemStack createTeamItem(Material material, String displayName, Team team) {
        ItemStack item = new ItemStack(material);
        ItemMeta meta = item.getItemMeta();

        if (meta == null) {
            return item;
        }

        List<String> lore = new ArrayList<>();
        lore.add(ChatColor.GRAY + "Players on this team:");
        lore.add("");

        for (Player onlinePlayer : Bukkit.getOnlinePlayers()) {
            if (TheBreachPlayer.getPlayer(onlinePlayer).getTeam() == team) {
                if (team == Team.ATTACKER) {
                    lore.add("- " + ChatColor.RED + onlinePlayer.getName());
                } else {
                    lore.add("- " + ChatColor.BLUE + onlinePlayer.getName());
                }
            }
        }

        lore.add(ChatColor.GRAY + "-----------------");

        meta.setDisplayName(displayName);
        meta.setLore(lore);
        item.setItemMeta(meta);

        return item;
    }
}