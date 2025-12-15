package com.yixu.ConfigConfig;

import com.yixu.ConfigManager.ConfigManager;
import com.yixu.CustomFishingAddonToggle;
import org.bukkit.configuration.file.FileConfiguration;

public class ConfigConfig {

    private final CustomFishingAddonToggle customFishingAddonToggleAPI;
    private final ConfigManager configManager;

    public ConfigConfig() {
        this.customFishingAddonToggleAPI = CustomFishingAddonToggle.getInstance();
        this.configManager = customFishingAddonToggleAPI.getConfigManager();
    }

    public String getEnabledPermission() {
        FileConfiguration config = configManager.getConfig("config.yml");
        return config.getString("Enabled_Permission");
    }

}
