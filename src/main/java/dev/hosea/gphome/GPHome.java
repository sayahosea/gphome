package dev.hosea.gphome;

import me.ryanhamshire.GriefPrevention.GriefPrevention;
import org.bukkit.Bukkit;
import org.bukkit.plugin.java.JavaPlugin;

import static org.bukkit.Bukkit.getPluginManager;

public final class GPHome extends JavaPlugin {

    public static GPHome instance;
    public static GriefPrevention GPInstance;

    @Override
    public void onEnable() {
        if (!getPluginManager().isPluginEnabled("GriefPrevention")) {
            getLogger().warning("Could not find GriefPrevention plugin.");
            Bukkit.getPluginManager().disablePlugin(this);
            return;
        }

        instance = this;
        GPInstance = GriefPrevention.instance;

        registerCommand("gphome", new Command());
    }
}
