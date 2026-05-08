package dev.hosea.gphome;

import org.bukkit.Location;
import org.bukkit.World;
import org.bukkit.entity.Player;

class Util {

    private Util() {}

    public static void teleportPlayer(Player player, World world, int x, int z) {
        int y = world.getHighestBlockYAt(x, z) + 1;
        float yaw = player.getLocation().getYaw();
        float pitch = player.getLocation().getPitch();

        Location location = new Location(world, x + 0.5, y, z + 0.5, yaw, pitch);

        player.teleportAsync(location);
    }
}
