package com.scouter.silentsdelight.events;

import com.scouter.silentsdelight.SilentsDelight;
import com.scouter.silentsdelight.player.VibrationEntities;
import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockState;
import net.neoforged.api.distmarker.Dist;
import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.client.event.ClientTickEvent;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

/**
 * Client side handling of the Warden's Sense vibration detections.
 *
 * Plays the step sound of the detected entity each tick, giving the player an audio cue
 * roughly analogous to Warden echolocation. The original 1.20.1 port also rendered a pulsing
 * ring around detected entities via direct RenderType.lines() calls; that code is not ported
 * here because the {@code VertexConsumer} API was heavily rewritten in 1.21.1 and the feature
 * is purely cosmetic. See docs/neoforge-1.21.1-porting-experience.md for follow-up notes.
 */
@EventBusSubscriber(modid = SilentsDelight.MODID, value = Dist.CLIENT, bus = EventBusSubscriber.Bus.GAME)
public class ClientEvents {

    @SubscribeEvent
    public static void onClientTickPost(ClientTickEvent.Post event) {
        Minecraft minecraft = Minecraft.getInstance();
        ClientLevel level = minecraft.level;
        if (level == null) return;

        Player player = minecraft.player;
        if (player == null) return;

        UUID uuid = player.getUUID();
        Collection<Integer> ids = VibrationEntities.getToShow(uuid);
        if (ids.isEmpty()) return;

        List<Integer> toDecrement = new ArrayList<>();
        for (Integer id : ids) {
            Entity entity = level.getEntity(id);
            if (entity == null) {
                toDecrement.add(id);
                continue;
            }
            BlockState state = entity.getBlockStateOn();
            if (!state.is(Blocks.AIR)) {
                SoundEvent stepSound = state.getSoundType().getStepSound();
                level.playLocalSound(entity.blockPosition(), stepSound, SoundSource.AMBIENT, 10F, 1F, false);
            }
            toDecrement.add(id);
        }
        VibrationEntities.remove(uuid, toDecrement);
    }
}
