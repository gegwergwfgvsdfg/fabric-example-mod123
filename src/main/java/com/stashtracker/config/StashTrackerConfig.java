package com.stashtracker.config;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import net.fabricmc.loader.api.FabricLoader;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

public class StashTrackerConfig {
    private static final Gson GSON = new GsonBuilder().setPrettyPrinting().create();
    private static final Path CONFIG_PATH = FabricLoader.getInstance().getConfigDir().resolve("stashtracker.json");

    private int scanRadius = 96;
    private int verticalScanRadius = 48;
    private int minClusterSize = 3;
    private int clusterMergeDistance = 8;
    private int tickInterval = 10;
    private int maxTrackedClusters = 12;
    private boolean enabled = true;
    private boolean showDistance = true;
    private boolean showDirectionArrow = true;
    private boolean showCoordinates = true;
    private boolean showClusterCount = true;
    private boolean trackEnderChests = true;
    private boolean trackTrappedChests = true;
    private boolean trackBarrels = true;
    private boolean trackShulkerBoxes = true;
    private boolean trackHoppers = false;
    private boolean trackDispensers = false;
    private boolean trackDroppers = false;
    private boolean ignoreVillageStructures = true;
    private boolean playSoundOnNewStash = true;
    private float soundVolume = 0.6f;
    private int hudOffsetX = 8;
    private int hudOffsetY = 8;
    private int hudColorPrimary = 0xFFFFAA00;
    private int hudColorSecondary = 0xFFFFFFFF;
    private int hudBackgroundColor = 0x88000000;
    private double newClusterAlertDistance = 64.0;

    public static StashTrackerConfig loadOrCreate() {
        try {
            if (Files.exists(CONFIG_PATH)) {
                String json = Files.readString(CONFIG_PATH);
                StashTrackerConfig loaded = GSON.fromJson(json, StashTrackerConfig.class);
                if (loaded != null) {
                    return loaded;
                }
            }
        } catch (IOException ignored) {
        }
        StashTrackerConfig fresh = new StashTrackerConfig();
        fresh.save();
        return fresh;
    }

    public void save() {
        try {
            Files.createDirectories(CONFIG_PATH.getParent());
            Files.writeString(CONFIG_PATH, GSON.toJson(this));
        } catch (IOException ignored) {
        }
    }

    // getters and setters as in original
    public int getScanRadius() { return scanRadius; }
    public int getVerticalScanRadius() { return verticalScanRadius; }
    public int getMinClusterSize() { return minClusterSize; }
    public int getClusterMergeDistance() { return clusterMergeDistance; }
    public int getTickInterval() { return tickInterval; }
    public int getMaxTrackedClusters() { return maxTrackedClusters; }
    public boolean isEnabled() { return enabled; }
    public boolean showDistance() { return showDistance; }
    public boolean showDirectionArrow() { return showDirectionArrow; }
    public boolean showCoordinates() { return showCoordinates; }
    public boolean showClusterCount() { return showClusterCount; }
    public boolean trackEnderChests() { return trackEnderChests; }
    public boolean trackTrappedChests() { return trackTrappedChests; }
    public boolean trackBarrels() { return trackBarrels; }
    public boolean trackShulkerBoxes() { return trackShulkerBoxes; }
    public boolean trackHoppers() { return trackHoppers; }
    public boolean trackDispensers() { return trackDispensers; }
    public boolean trackDroppers() { return trackDroppers; }
    public boolean ignoreVillageStructures() { return ignoreVillageStructures; }
    public boolean playSoundOnNewStash() { return playSoundOnNewStash; }
    public float getSoundVolume() { return soundVolume; }
    public int getHudOffsetX() { return hudOffsetX; }
    public int getHudOffsetY() { return hudOffsetY; }
    public int getHudColorPrimary() { return hudColorPrimary; }
    public int getHudColorSecondary() { return hudColorSecondary; }
    public int getHudBackgroundColor() { return hudBackgroundColor; }
    public double getNewClusterAlertDistance() { return newClusterAlertDistance; }

    public void setEnabled(boolean enabled) { this.enabled = enabled; save(); }
    public void toggleEnabled() { this.enabled = !this.enabled; save(); }
}