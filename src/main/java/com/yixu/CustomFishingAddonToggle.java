package com.yixu;

import com.yixu.Command.CommandManager;
import com.yixu.Command.CommandTabCompleter;
import com.yixu.ConfigConfig.ConfigConfig;
import com.yixu.ConfigManager.ConfigManager;
import com.yixu.Event.EventManager;
import net.luckperms.api.LuckPerms;
import net.luckperms.api.LuckPermsProvider;
import org.bukkit.plugin.java.JavaPlugin;

public final class CustomFishingAddonToggle extends JavaPlugin {

    private static CustomFishingAddonToggle instance;

    private ConfigManager configManager;

    private LuckPerms luckPerms;

    private ConfigConfig configConfig;

    @Override
    public void onEnable() {

        instance = this;

        this.configManager = new ConfigManager(this);

        this.luckPerms = LuckPermsProvider.get();

        new EventManager(this).registerEvents();

        this.configConfig = new ConfigConfig();

        getCommand("cftoggle").setExecutor(new CommandManager());
        getCommand("cftoggle").setTabCompleter(new CommandTabCompleter());

        getLogger().info("CustomFishingAddon-Toggle 插件已加载！");

    }

    @Override
    public void onDisable() {
        getLogger().info("CustomFishingAddon-Toggle 插件已卸载！");
    }

    public static CustomFishingAddonToggle getInstance() {
        return instance;
    }

    public ConfigManager getConfigManager() {
        return configManager;
    }

    public LuckPerms getLuckPerms() {
        return luckPerms;
    }

    public ConfigConfig getConfigConfig() {
        return configConfig;
    }
}
