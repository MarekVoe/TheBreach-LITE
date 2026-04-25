package dev.marekvoe.thebreach.commands.subcommands;

import dev.marekvoe.thebreach.TheBreachPlugin;
import org.bukkit.entity.Player;

import java.util.Arrays;

public class TheBreachAddObjectiveSubCommand implements ITheBreachSubCommand {

    private final TheBreachPlugin plugin;

    public TheBreachAddObjectiveSubCommand(TheBreachPlugin plugin) {
        this.plugin = plugin;
    }

    @Override
    public String getName() {
        return "objective";
    }

    @Override
    public void execute(Player player, String[] args) {

        if (args.length < 2) {
            sendUsage(player);
            return;
        }

        switch (args[1].toLowerCase()) {

            case "add" -> handleAdd(player, args);

            default -> player.sendMessage("§cUnknown objective action");
        }
    }

    private void handleAdd(Player player, String[] args) {

        if (args.length < 5) {
            player.sendMessage("§cUsage: /thebreach objective add <map> <type> <id>");
            return;
        }

        String map = args[2].toLowerCase();
        String type = args[3].toLowerCase();
        String id = args[4];

        String path = "maps." + map + ".objectives." + id;

        var cfg = plugin.getConfigManager().getMapsConfig();

        cfg.set(path + ".type", type);
        cfg.set(path + ".id", id);

        // placeholder pro wizard
        cfg.set(path + ".region.pos1.world", null);
        cfg.set(path + ".region.pos1.x", null);
        cfg.set(path + ".region.pos1.y", null);
        cfg.set(path + ".region.pos1.z", null);

        cfg.set(path + ".region.pos2.world", null);
        cfg.set(path + ".region.pos2.x", null);
        cfg.set(path + ".region.pos2.y", null);
        cfg.set(path + ".region.pos2.z", null);

        plugin.getConfigManager().saveConfigs();

        player.sendMessage("§aObjective added: " + id + " (" + type + ")");
    }

    private void sendUsage(Player player) {
        player.sendMessage("§cUsage:");
        player.sendMessage("§7/thebreach objective add <map> <type> <id>");
    }
}