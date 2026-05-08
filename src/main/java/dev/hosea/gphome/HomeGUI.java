package dev.hosea.gphome;

import de.themoep.inventorygui.GuiElementGroup;
import de.themoep.inventorygui.InventoryGui;
import de.themoep.inventorygui.StaticGuiElement;
import org.bukkit.Bukkit;
import org.bukkit.Location;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NonNull;

import java.util.Vector;

public class HomeGUI {
    Player player;
    Vector<LandCoordinate> coords;
    InventoryGui gui;

    String[] guiSetup = {
            "         ",
            " ggggggg ",
            " ggggggg ",
            " ggggggg ",
            "         ",
            "         ",
    };

    public HomeGUI(Player player, Vector<LandCoordinate> coords) {
        this.player = player;
        this.coords = coords;
    }

    public void open() {
        gui = new InventoryGui(GPHome.instance, player, "&0Claim List", guiSetup);
        GuiElementGroup group = new GuiElementGroup('g');

        int i = 1;
        for (LandCoordinate land : coords) {
            String itemName = "&fClaim #" + i;
            int x = land.x();
            int z = land.z();

            StaticGuiElement el = getStaticGuiElement(itemName, x, z);
            group.addElement(el);

            i++;
        }

        gui.addElement(group);

        gui.show(player);
    }

    private @NonNull StaticGuiElement getStaticGuiElement(String itemName, int x, int z) {
        return new StaticGuiElement(
                'e',
                new ItemStack(Material.GOLD_INGOT),
                1,
                click -> teleportPlayer(player, x, z),
                itemName,
                "&bx = " + x,
                "&bz = " + z,
                "&r",
                "&aClick to teleport"
        );
    }

    private boolean teleportPlayer(Player player, int x, int z) {
        World world = Bukkit.getWorlds().getFirst();

        int y = world.getHighestBlockYAt(x, z) + 1;
        float yaw = player.getLocation().getYaw();
        float pitch = player.getLocation().getPitch();

        // + 0.5 to teleport to the block center
        Location location = new Location(world, x + 0.5, y, z + 0.5, yaw, pitch);
        player.teleportAsync(location);

        gui.close();
        return true;
    }
}
