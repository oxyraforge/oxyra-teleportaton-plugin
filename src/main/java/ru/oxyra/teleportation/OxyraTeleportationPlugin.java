package ru.oxyra.teleportation;

import org.bukkit.plugin.java.JavaPlugin;
import ru.oxyra.teleportation.command.RtpCommand;

public final class OxyraTeleportationPlugin extends JavaPlugin {

    @Override
    public void onEnable() {
        registerCommand("rtp", new RtpCommand());
        getLogger().info("[OxyraTeleportationPlugin] Enabled");
    }

    @Override
    public void onDisable() {
        getLogger().info("[OxyraTeleportationPlugin] Disabled");
    }
}
