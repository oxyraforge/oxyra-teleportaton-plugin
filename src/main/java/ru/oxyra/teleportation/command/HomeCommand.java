package ru.oxyra.teleportation.command;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import org.bukkit.Location;
import org.bukkit.entity.Player;
import ru.oxyra.teleportation.service.ConfigService;

public final class HomeCommand implements BasicCommand {

    private final ConfigService configService;

    public HomeCommand(ConfigService configService) {
        this.configService = configService;
    }

    @Override
    public void execute(CommandSourceStack source, String[] args) {
        if (!(source.getSender() instanceof Player player)) {
            source.getSender().sendPlainMessage("Команда доступна только игрокам.");
            return;
        }

        Location home = configService.getHomes().getLocation(player.getUniqueId().toString());
        if (home == null) {
            player.sendPlainMessage("Сначала установи точку дома командой /sethome.");
            return;
        }
        if (!home.isWorldLoaded() || !player.teleport(home)) {
            player.sendPlainMessage("Не удалось телепортироваться домой.");
        }
    }
}
