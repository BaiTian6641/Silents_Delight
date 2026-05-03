package com.scouter.silentsdelight.message;

import com.scouter.silentsdelight.SilentsDelight;
import com.scouter.silentsdelight.player.VibrationEntities;
import net.minecraft.network.FriendlyByteBuf;
import net.minecraft.network.codec.StreamCodec;
import net.minecraft.network.protocol.common.custom.CustomPacketPayload;
import net.neoforged.neoforge.network.handling.IPayloadContext;

import java.util.UUID;

public record EntityRenderOutlineMessage(UUID sender, int entityId) implements CustomPacketPayload {

    public static final CustomPacketPayload.Type<EntityRenderOutlineMessage> TYPE =
            new CustomPacketPayload.Type<>(SilentsDelight.prefix("entity_render_outline"));

    public static final StreamCodec<FriendlyByteBuf, EntityRenderOutlineMessage> STREAM_CODEC =
            StreamCodec.of(
                    (buf, msg) -> {
                        buf.writeUUID(msg.sender);
                        buf.writeVarInt(msg.entityId);
                    },
                    buf -> new EntityRenderOutlineMessage(buf.readUUID(), buf.readVarInt())
            );

    @Override
    public Type<? extends CustomPacketPayload> type() {
        return TYPE;
    }

    public static void handle(EntityRenderOutlineMessage msg, IPayloadContext context) {
        context.enqueueWork(() -> VibrationEntities.addToShow(msg.sender(), msg.entityId()));
    }
}
