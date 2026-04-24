package com.jenrex.shatteredsky;

import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

/**
 * ShatteredSky — Main mod class.
 *
 * Think of this like the "front door" of our mod. NeoForge knocks on this door
 * first when loading, and from here we tell the game about everything our mod adds.
 */
@Mod(ShatteredSky.MOD_ID)
public class ShatteredSky {

    // This is our mod's unique ID — it must match what's in neoforge.mods.toml
    public static final String MOD_ID = "shatteredsky";

    // A logger lets us print messages to the game console for debugging
    public static final Logger LOGGER = LogManager.getLogger(MOD_ID);

    /**
     * NeoForge automatically calls this constructor when loading our mod.
     * The IEventBus is like a radio station — we "tune in" to events
     * (like "game is starting" or "world is loading") so we can react to them.
     */
    public ShatteredSky(IEventBus modEventBus) {
        LOGGER.info("Shattered Skies is loading... The void awaits.");

        // In future phases, we'll register our biomes, effects, and items here.
        // For now, this is enough to get the mod to appear in the game!
    }
}