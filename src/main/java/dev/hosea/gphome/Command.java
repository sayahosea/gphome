package dev.hosea.gphome;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import me.ryanhamshire.GriefPrevention.Claim;
import org.bukkit.World;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NonNull;
import me.ryanhamshire.GriefPrevention.PlayerData;

import java.util.Vector;

class Command implements BasicCommand {
    @Override
    public void execute(@NonNull CommandSourceStack commandSourceStack, String @NonNull [] args) {
        if (!(commandSourceStack.getExecutor() instanceof Player player)) {
            commandSourceStack.getSender().sendMessage("Sorry but this is player-only command.");
            return;
        }

        PlayerData data = GPHome.GPInstance.dataStore.getPlayerData(player.getUniqueId());
        Vector<Claim> claims = data.getClaims();

        Vector<ClaimLocation> claimLocations = new Vector<>();

        for (Claim claim : claims) {
            World world = claim.getGreaterBoundaryCorner().getWorld();
            int x = claim.getGreaterBoundaryCorner().getBlockX();
            int z = claim.getGreaterBoundaryCorner().getBlockZ();

            ClaimLocation coor = new ClaimLocation(world, x, z);
            claimLocations.add(coor);
        }

        new HomeGUI(player, claimLocations).open();
    }

    @Override
    public boolean canUse(@NonNull CommandSender sender) {
        return true;
    }
}
