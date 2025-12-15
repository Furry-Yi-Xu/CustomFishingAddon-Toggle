package com.yixu.Event.CustomFishing;

import com.yixu.ConfigConfig.ConfigConfig;
import com.yixu.CustomFishingAddonToggle;
import com.yixu.Util.Permission.PermissionUtil;
import net.momirealms.customfishing.api.event.RodCastEvent;
import org.bukkit.entity.Player;
import org.bukkit.event.EventHandler;
import org.bukkit.event.EventPriority;
import org.bukkit.event.Listener;


public class RodCastListener implements Listener {

    @EventHandler(priority = EventPriority.HIGHEST)
    public void onRodCast(RodCastEvent event) {

        Player player = event.getPlayer();

        CustomFishingAddonToggle instance = CustomFishingAddonToggle.getInstance();

        ConfigConfig configConfig = instance.getConfigConfig();
        String permission = configConfig.getEnabledPermission();

        if (!PermissionUtil.hasPermission(player, permission)) {
            event.setCancelled(true);
        }

    }
}
