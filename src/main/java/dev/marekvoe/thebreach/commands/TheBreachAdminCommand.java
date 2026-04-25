package dev.marekvoe.thebreach.commands;

import dev.marekvoe.thebreach.TheBreachPlugin;
import dev.marekvoe.thebreach.commands.subcommands.*;
import org.bukkit.ChatColor;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;

@CommandInfo(name = "thebreach", permission = "thebreach.admin", requiresPlayer = true)
public class TheBreachAdminCommand extends PluginCommand {

    private final Map<String, ITheBreachSubCommand> subCommands = new HashMap<>();

    public TheBreachAdminCommand(TheBreachPlugin plugin) {
        super(plugin);

        register(new TheBreachHelpSubCommand());
        register(new TheBreachReloadSubCommand(plugin));
        register(new TheBreachStartSubCommand(plugin));
        register(new TheBreachWizardSubCommand(plugin));
        register(new TheBreachCreateSubCommand(plugin));
        register(new TheBreachMapsListSubCommand(plugin));
        register(new TheBreachAddObjectiveSubCommand(plugin));
    }

    private void register(ITheBreachSubCommand subCommand) {
        subCommands.put(subCommand.getName().toLowerCase(), subCommand);
    }

    @Override
    public void execute(Player player, String[] args) {
        if (args.length == 0) {
            subCommands.get("help").execute(player, args);
            return;
        }

        ITheBreachSubCommand subCommand = subCommands.get(args[0].toLowerCase());
        if (subCommand == null) {
            player.sendMessage(ChatColor.RED + "Unknown subcommand. Use /thebreach help");
            return;
        }

        subCommand.execute(player, args);
    }
}