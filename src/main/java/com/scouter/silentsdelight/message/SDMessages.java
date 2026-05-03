package com.scouter.silentsdelight.message;

import com.scouter.silentsdelight.SilentsDelight;
import net.minecraft.server.level.ServerPlayer;
import net.neoforged.neoforge.network.PacketDistributor;

public class SDMessages {

    /**
     * Broadcast a payload to every connected player (server-side).
     */
    public static void sendToAllClients(EntityRenderOutlineMessage message) {
        if (net.neoforged.neoforge.server.ServerLifecycleHooks.getCurrentServer() == null) return;
        for (ServerPlayer player : net.neoforged.neoforge.server.ServerLifecycleHooks.getCurrentServer().getPlayerList().getPlayers()) {
            PacketDistributor.sendToPlayer(player, message);
        }
    }
}
