package ru.oxyra.teleportation.command;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.entity.Player;

import java.util.Random;

public class RtpCommand implements BasicCommand {

    private static final int RTP_RADIUS = 10_000;

    @Override
    public void execute(CommandSourceStack source, String[] args) {
        if (!(source.getSender() instanceof Player player)) {
            source.getSender().sendPlainMessage("Command only for players");
            return;
        }

        Random random = new Random();
        int x = random.nextInt(-RTP_RADIUS, RTP_RADIUS + 1);
        int z = random.nextInt(-RTP_RADIUS, RTP_RADIUS + 1);
        World world = player.getWorld();

        for (int y = world.getMaxHeight() - 1; y >= world.getMinHeight(); y--) {
            Block ground = world.getBlockAt(x, y, z);
            if (ground.isSolid()) {
                player.teleport(new Location(world, x + 0.5, y + 1, z + 0.5));
                return;
            }
        }
    }
}
