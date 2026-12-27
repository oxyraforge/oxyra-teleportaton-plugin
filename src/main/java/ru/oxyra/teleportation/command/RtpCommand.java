package ru.oxyra.teleportation.command;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.block.Block;
import org.bukkit.configuration.file.YamlConfiguration;
import org.bukkit.entity.Player;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.UUID;

public class RtpCommand implements BasicCommand {

    private final int radius;
    private final int maxAttempts;
    private final long cooldownMs;

    private final Map<UUID, Long> cooldowns = new HashMap<>();

    public RtpCommand(YamlConfiguration config) {
        radius = config.getInt("rtp.radius");
        maxAttempts = config.getInt("rtp.max-attempts", 5);
        if (maxAttempts < 1) {
            throw new IllegalArgumentException("rtp.max-attempts must be at least 1");
        }
        cooldownMs = config.getInt("rtp.cooldown-seconds") * 1000L;
        if (radius < 1 || radius > 30_000_000 || cooldownMs < 0) {
            throw new IllegalArgumentException("Expected rtp.radius in 1..30000000 and rtp.cooldown-seconds >= 0");
        }
    }

    @Override
    public void execute(CommandSourceStack source, String[] args) {
        if (!(source.getSender() instanceof Player player)) {
            source.getSender().sendPlainMessage("Command only for players");
            return;
        }

        UUID playerId = player.getUniqueId();
        long remaining = cooldowns.getOrDefault(playerId, 0L) - System.currentTimeMillis();
        if (remaining > 0) {
            long seconds = (remaining + 999) / 1000;
            player.sendPlainMessage("До следующего /rtp осталось " + seconds + " сек.");
            return;
        }

        Random random = new Random();
        World world = player.getWorld();

        for (int attempt = 0; attempt < maxAttempts; attempt++) {
            int x = random.nextInt(-radius, radius + 1);
            int z = random.nextInt(-radius, radius + 1);
            Location destination = findDestination(world, x, z);
            if (destination != null && player.teleport(destination)) {
                cooldowns.put(playerId, System.currentTimeMillis() + cooldownMs);
                return;
            }
        }
        player.sendPlainMessage("Не удалось телепортироваться. Попробуй /rtp ещё раз.");
    }

    private Location findDestination(World world, int x, int z) {
        for (int y = world.getMaxHeight() - 1; y >= world.getMinHeight(); y--) {
            Block ground = world.getBlockAt(x, y, z);
            if (ground.isSolid()) {
                return new Location(world, x + 0.5, y + 1, z + 0.5);
            }
        }
        return null;
    }
}
