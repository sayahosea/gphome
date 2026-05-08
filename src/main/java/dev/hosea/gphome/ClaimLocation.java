package dev.hosea.gphome;

import org.bukkit.World;

record ClaimLocation(
        World world,
        int x,
        int z
) {}
