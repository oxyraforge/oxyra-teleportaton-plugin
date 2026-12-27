package ru.oxyra.teleportation.service;

import org.bukkit.Location;
import org.bukkit.configuration.InvalidConfigurationException;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.plugin.java.JavaPlugin;

import java.io.File;
import java.io.IOException;
import java.util.UUID;
import java.util.logging.Level;

public final class ConfigService {

    private final JavaPlugin plugin;
    private final YamlConfiguration homes = new YamlConfiguration();
    private File homesFile;

    public ConfigService(JavaPlugin plugin) {
        this.plugin = plugin;
    }

    public void initialize() {
        plugin.saveDefaultConfig();
        homesFile = new File(plugin.getDataFolder(), "homes.yml");
        try {
            if (homesFile.exists()) {
                homes.load(homesFile);
            } else {
                homes.save(homesFile);
            }
        } catch (IOException | InvalidConfigurationException e) {
            throw new IllegalStateException("Cannot initialize homes.yml", e);
        }
    }

    public YamlConfiguration getConfig() {
        return (YamlConfiguration) plugin.getConfig();
    }

    public YamlConfiguration getHomes() {
        return homes;
    }

    public boolean saveHome(UUID playerId, Location location) {
        String key = playerId.toString();
        Object previous = homes.get(key);
        homes.set(key, location);
        try {
            homes.save(homesFile);
            return true;
        } catch (IOException e) {
            homes.set(key, previous);
            plugin.getLogger().log(Level.SEVERE, "Cannot save homes.yml", e);
            return false;
        }
    }
}
