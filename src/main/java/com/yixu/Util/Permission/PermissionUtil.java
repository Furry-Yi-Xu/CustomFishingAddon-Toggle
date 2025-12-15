package com.yixu.Util.Permission;

import com.yixu.CustomFishingAddonToggle;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.cacheddata.CachedPermissionData;
import net.luckperms.api.model.user.User;
import net.luckperms.api.node.Node;
import net.luckperms.api.node.types.PermissionNode;
import org.bukkit.entity.Player;

import java.util.UUID;

public class PermissionUtil {

    private static final CustomFishingAddonToggle instance = CustomFishingAddonToggle.getInstance();
    private static final LuckPerms luckPerms = instance.getLuckPerms();

    /** 检查玩家是否拥有权限 */
    public static boolean hasPermission(Player player, String permission) {
        UUID uuid = player.getUniqueId();
        User user = luckPerms.getUserManager().getUser(uuid);

        if (user == null) {
            return false;
        }

        CachedPermissionData permissionData = user.getCachedData().getPermissionData();
        return permissionData.checkPermission(permission).asBoolean();
    }

    /** 给玩家添加权限节点 */
    public static void addPermission(Player player, String permission) {
        UUID uuid = player.getUniqueId();
        User user = luckPerms.getUserManager().getUser(uuid);

        if (user == null) {
            return;
        }

        CachedPermissionData permissionData = user.getCachedData().getPermissionData();

        if (permissionData.checkPermission(permission).asBoolean()) {
            return;
        }

        Node node = PermissionNode.builder(permission).build();
        user.data().add(node);

        luckPerms.getUserManager().saveUser(user);
    }

    /** 移除玩家的权限节点 */
    public static void removePermission(Player player, String permission) {
        UUID uuid = player.getUniqueId();
        User user = luckPerms.getUserManager().getUser(uuid);

        if (user == null) {
            return;
        }

        Node node = PermissionNode.builder(permission).build();
        user.data().remove(node);

        luckPerms.getUserManager().saveUser(user);
    }
}
