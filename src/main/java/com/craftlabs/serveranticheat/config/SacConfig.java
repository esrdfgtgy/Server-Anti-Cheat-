package com.craftlabs.serveranticheat.config;

import net.minecraftforge.common.ForgeConfigSpec;

/** Persistent, server-authoritative configuration. Defaults are deliberately conservative. */
public final class SacConfig {
    private SacConfig() {}

    public static final ForgeConfigSpec SPEC;
    public static final ForgeConfigSpec.BooleanValue ENABLED;
    public static final ForgeConfigSpec.BooleanValue TEST_MODE;
    public static final ForgeConfigSpec.BooleanValue CHECK_MOVEMENT;
    public static final ForgeConfigSpec.BooleanValue CHECK_COMBAT;
    public static final ForgeConfigSpec.BooleanValue CHECK_MINING;
    public static final ForgeConfigSpec.BooleanValue LOG_ONLY;
    public static final ForgeConfigSpec.IntValue MIN_CONFIDENCE;
    public static final ForgeConfigSpec.IntValue ALERT_COOLDOWN_SECONDS;

    static {
        ForgeConfigSpec.Builder b = new ForgeConfigSpec.Builder();
        b.push("general");
        ENABLED = b.comment("Master switch for anti-cheat processing.").define("enabled", true);
        TEST_MODE = b.comment("Record detections but never punish players.").define("testMode", true);
        LOG_ONLY = b.comment("Write findings to logs/cases only; do not kick or ban.").define("logOnly", true);
        b.pop();

        b.push("checks");
        CHECK_MOVEMENT = b.comment("Enable movement anomaly checks when game-event integration is added.").define("movement", true);
        CHECK_COMBAT = b.comment("Enable combat checks when game-event integration is added.").define("combat", true);
        CHECK_MINING = b.comment("Enable mining/X-ray pattern checks when game-event integration is added.").define("mining", true);
        MIN_CONFIDENCE = b.comment("Minimum confidence score required for a report (0-100).").defineInRange("minimumConfidence", 85, 1, 100);
        b.pop();

        b.push("notifications");
        ALERT_COOLDOWN_SECONDS = b.comment("Minimum seconds between repeated alerts for the same player and check.").defineInRange("cooldownSeconds", 30, 1, 3600);
        b.pop();
        SPEC = b.build();
    }
}
