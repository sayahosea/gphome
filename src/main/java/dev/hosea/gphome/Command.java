package dev.hosea.gphome;

import io.papermc.paper.command.brigadier.BasicCommand;
import io.papermc.paper.command.brigadier.CommandSourceStack;
import me.ryanhamshire.GriefPrevention.Claim;
import org.bukkit.command.CommandSender;
import org.bukkit.entity.Player;
import org.jspecify.annotations.NonNull;
import me.ryanhamshire.GriefPrevention.PlayerData;

import java.util.Vector;

public class Command implements BasicCommand {
    @Override
    public void execute(@NonNull CommandSourceStack commandSourceStack, String @NonNull [] args) {
        if (!(commandSourceStack.getExecutor() instanceof Player player)) {
            commandSourceStack.getSender().sendMessage("Sorry but this is player-only command.");
            return;
        }

        PlayerData data = GPHome.GPInstance.dataStore.getPlayerData(player.getUniqueId());
        Vector<Claim> claims = data.getClaims();

        Vector<LandCoordinate> coords = new Vector<>();

        for (Claim claim : claims) {
            int x = claim.getGreaterBoundaryCorner().getBlockX();
            int z = claim.getGreaterBoundaryCorner().getBlockZ();

            LandCoordinate coor = new LandCoordinate(x, z);
            coords.add(coor);
        }

        new HomeGUI(player, coords).open();
    }

    @Override
    public boolean canUse(@NonNull CommandSender sender) {
        return true;
    }
}
