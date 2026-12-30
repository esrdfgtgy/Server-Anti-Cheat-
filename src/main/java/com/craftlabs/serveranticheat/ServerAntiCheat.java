package com.craftlabs.serveranticheat;

import com.craftlabs.serveranticheat.config.SacConfig;
import net.minecraftforge.fml.ModLoadingContext;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.config.ModConfig;

/** Main Forge entry point. This first milestone deliberately keeps the bootstrap small. */
@Mod(ServerAntiCheat.MOD_ID)
public final class ServerAntiCheat {
    public static final String MOD_ID = "serveranticheat";

    public ServerAntiCheat() {
        ModLoadingContext.get().registerConfig(ModConfig.Type.COMMON, SacConfig.SPEC, "serveranticheat-common.toml");
    }
}
