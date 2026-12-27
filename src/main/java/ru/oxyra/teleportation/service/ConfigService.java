package ru.oxyra.teleportation.service;

import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

public final class ConfigService {

    private final JavaPlugin plugin;

    public ConfigService(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    public void initialize() {
        plugin.saveDefaultConfig();
    }

    public YamlConfiguration getConfig() {
        return (YamlConfiguration) plugin.getConfig();
    }
}
