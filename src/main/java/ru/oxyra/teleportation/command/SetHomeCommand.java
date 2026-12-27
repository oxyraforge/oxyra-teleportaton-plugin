package ru.oxyra.teleportation.command;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import org.bukkit.entity.Player;
import ru.oxyra.teleportation.service.ConfigService;

public final class SetHomeCommand implements BasicCommand {

    private final ConfigService configService;

    public SetHomeCommand(ConfigService configService) {
        this.configService = configService;
    }

    @Override
    public void execute(CommandSourceStack source, String[] args) {
        if (!(source.getSender() instanceof Player player)) {
            source.getSender().sendPlainMessage("Команда доступна только игрокам.");
            return;
        }

        if (configService.saveHome(player.getUniqueId(), player.getLocation())) {
            player.sendPlainMessage("Точка дома установлена.");
        } else {
            player.sendPlainMessage("Не удалось сохранить точку дома.");
        }
    }
}
