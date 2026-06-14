package com.stashtracker.client;

import com.stashtracker.config.StashTrackerConfig;
import com.stashtracker.detection.ChestClusterDetector;
import com.stashtracker.hud.StashTrackerHud;
import com.stashtracker.keybind.StashTrackerKeybinds;
import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;
import net.fabricmc.fabric.api.client.rendering.v1.HudRenderCallback;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class StashTrackerClient implements ClientModInitializer {
    public static final String MOD_ID = "stashtracker";
    public static final Logger LOGGER = LoggerFactory.getLogger(MOD_ID);

    private static ChestClusterDetector detector;
    private static StashTrackerConfig config;
    private static StashTrackerHud hud;

    @Override
    public void onInitializeClient() {
        config = StashTrackerConfig.loadOrCreate();
        detector = new ChestClusterDetector(config);
        hud = new StashTrackerHud(detector, config);

        StashTrackerKeybinds.register(detector, config);

        ClientTickEvents.END_CLIENT_TICK.register(detector::tick);
        HudRenderCallback.EVENT.register(hud::render);

        LOGGER.info("Stash Tracker initialized with scan radius {} and minimum cluster size {}",
                config.getScanRadius(), config.getMinClusterSize());
    }

    public static ChestClusterDetector getDetector() {
        return detector;
    }

    public static StashTrackerConfig getConfig() {
        return config;
    }
}