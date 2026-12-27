package ru.oxyra.teleportation;

import org.bukkit.plugin.java.JavaPlugin;
import ru.oxyra.teleportation.command.HomeCommand;
import ru.oxyra.teleportation.command.RtpCommand;
import ru.oxyra.teleportation.command.SetHomeCommand;
import ru.oxyra.teleportation.service.ConfigService;

public final class OxyraTeleportationPlugin extends JavaPlugin {

    private final ConfigService configService = new ConfigService(this);

    public ConfigService getConfigService() {
        return configService;
    }

    @Override
    public void onEnable() {
        configService.initialize();
        registerCommand("sethome", new SetHomeCommand(configService));
        registerCommand("home", new HomeCommand(configService));
        registerCommand("rtp", new RtpCommand(configService.getConfig()));
        getLogger().info("[OxyraTeleportationPlugin] Enabled");
    }

    @Override
    public void onDisable() {
        getLogger().info("[OxyraTeleportationPlugin] Disabled");
    }
}
