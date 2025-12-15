package com.yixu.Command.SubCommand;

import com.yixu.ConfigConfig.ConfigConfig;
import com.yixu.CustomFishingAddonToggle;
import com.yixu.Util.Message.MessageUtil;
import com.yixu.Util.Permission.PermissionUtil;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;

public class SubCommand {

    private final CommandSender sender;

    public SubCommand(CommandSender sender) {
        this.sender = sender;
    }

    public void turnOnStatus(Player player) {
        CustomFishingAddonToggle instance = CustomFishingAddonToggle.getInstance();

        ConfigConfig configConfig = instance.getConfigConfig();
        String permission = configConfig.getEnabledPermission();

        if (PermissionUtil.hasPermission(player, permission)) {
            return;
        }

        PermissionUtil.addPermission(player, permission);

        MessageUtil.sendMessage(player, "Command.Succeed-Turn-On");
    }

    public void turnOffStatus(Player player) {
        CustomFishingAddonToggle instance = CustomFishingAddonToggle.getInstance();

        ConfigConfig configConfig = instance.getConfigConfig();
        String permission = configConfig.getEnabledPermission();

        if (!PermissionUtil.hasPermission(player, permission)) {
            return;
        }

        PermissionUtil.removePermission(player, permission);

        MessageUtil.sendMessage(player, "Command.Succeed-Turn-Off");
    }

    public void reloadConfig() {
        CustomFishingAddonToggle.getInstance().getConfigManager().reloadAllConfigs();
        MessageUtil.sendMessage(sender, "Command.Succeed-Reload");
    }
}