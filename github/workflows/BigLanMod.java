package com.example.biglan;

import com.example.biglan.mixin.PlayerListAccessor;
import net.minecraft.server.MinecraftServer;
import net.minecraftforge.common.MinecraftForge;
import net.minecraftforge.event.server.ServerStartingEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

@Mod("biglan")
public class BigLanMod {
    /** Player limit for a singleplayer world opened to LAN (vanilla: 8). */
    public static final int MAX_PLAYERS = 456;

    public BigLanMod() {
        MinecraftForge.EVENT_BUS.register(this);
    }

    @SubscribeEvent
    public void onServerStarting(ServerStartingEvent event) {
        MinecraftServer server = event.getServer();
        if (!server.isDedicatedServer()) {
            ((PlayerListAccessor) (Object) server.getPlayerList()).biglan$setMaxPlayers(MAX_PLAYERS);
        }
    }
}
