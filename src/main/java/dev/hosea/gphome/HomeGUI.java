package dev.hosea.gphome;

import de.themoep.inventorygui.GuiElementGroup;
import de.themoep.inventorygui.GuiPageElement;
import de.themoep.inventorygui.InventoryGui;
import de.themoep.inventorygui.StaticGuiElement;
import org.bukkit.Material;
import org.bukkit.World;
import org.bukkit.entity.Player;
import org.bukkit.inventory.ItemStack;
import org.jspecify.annotations.NonNull;

import java.util.Vector;

class HomeGUI {
    Player player;
    Vector<ClaimLocation> claimLocations;
    InventoryGui gui;

    String[] guiSetup = {
            "         ",
            " ggggggg ",
            " ggggggg ",
            " ggggggg ",
            "         ",
            " p     n ",
    };

    public HomeGUI(Player player, Vector<ClaimLocation> claimLocations) {
        this.player = player;
        this.claimLocations = claimLocations;
    }

    public void open() {
        gui = new InventoryGui(GPHome.instance, player, "&0Claim List", guiSetup);

        addClaimElements();
        addPreviousPageElement();
        addNextPageElement();

        gui.show(player);
    }

    private void addClaimElements() {
        GuiElementGroup group = new GuiElementGroup('g');

        int i = 1;
        for (ClaimLocation claim : claimLocations) {
            String itemName = "&fClaim #" + i;
            World world = claim.world();
            int x = claim.x();
            int z = claim.z();

            StaticGuiElement el = getStaticGuiElement(itemName, world, x, z);
            group.addElement(el);

            i++;
        }

        gui.addElement(group);
    }

    private void addPreviousPageElement() {
        gui.addElement(
            new GuiPageElement(
                'p',
                new ItemStack(Material.ARROW),
                GuiPageElement.PageAction.PREVIOUS,
                "&fPrevious page (%prevpage%)"
            )
        );
    }

    private void addNextPageElement() {
        gui.addElement(
            new GuiPageElement(
                'n',
                new ItemStack(Material.ARROW),
                GuiPageElement.PageAction.NEXT,
                "&fNext page (%nextpage%)"
            )
        );
    }

    private @NonNull StaticGuiElement getStaticGuiElement(String itemName, World world, int x, int z) {
        return new StaticGuiElement(
                'e',
                new ItemStack(Material.GOLD_INGOT),
                1,
                click -> teleportPlayer(player, world, x, z),
                itemName,
                "&bx = " + x,
                "&bz = " + z,
                "&bWorld = " + world.getName(),
                "&r",
                "&aClick to teleport"
        );
    }

    private boolean teleportPlayer(Player player, World world, int x, int z) {
        Util.teleportPlayer(player, world, x, z);
        gui.close();
        return true;
    }
}
