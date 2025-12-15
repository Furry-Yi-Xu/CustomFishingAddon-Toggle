package com.yixu.Command;

import com.yixu.Command.SubCommand.SubCommand;
import com.yixu.Util.Message.MessageUtil;
import com.yixu.Util.Permission.PermissionUtil;
import org.bukkit.command.Command;
import org.bukkit.command.CommandExecutor;
import org.bukkit.command.CommandSender;
import org.bukkit.command.ConsoleCommandSender;
import org.bukkit.entity.Player;

public class CommandManager implements CommandExecutor {

    @Override
    public boolean onCommand(CommandSender sender, Command command, String label, String[] args) {

        String subCommand = args[0].toLowerCase();

        if (sender instanceof ConsoleCommandSender consoleCommandSender) {
            if (!subCommand.equals("reload")) {
                MessageUtil.sendMessage(consoleCommandSender, "Command.Only-Player-Can-Run-This-Command");
                return false;
            }
        }

        if (sender instanceof Player player) {
            if (!PermissionUtil.hasPermission(player, "cftoggle." + subCommand)) {
                MessageUtil.sendMessage(player, "Command.No-Permission-Command");
                return false;
            }
        }

        if (args.length == 0) {
            MessageUtil.sendMessage(sender, "Command.Usage-Command");
            return false;
        }

        switch (subCommand) {
            case "on":
                new SubCommand(sender).turnOnStatus((Player)sender);
                return true;

            case "off":
                new SubCommand(sender).turnOffStatus((Player)sender);
                return true;

            case "reload":
                new SubCommand(sender).reloadConfig();
                return true;

            default:
                MessageUtil.sendMessage(sender, "Command.Usage-Command");
                return false;
        }
    }
}
