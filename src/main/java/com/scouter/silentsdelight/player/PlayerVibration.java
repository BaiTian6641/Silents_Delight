package com.scouter.silentsdelight.player;

import com.scouter.silentsdelight.effects.SDEffects;
import com.scouter.silentsdelight.message.EntityRenderOutlineMessage;
import com.scouter.silentsdelight.message.SDMessages;
import net.minecraft.core.BlockPos;
import net.minecraft.core.Holder;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.tags.GameEventTags;
import net.minecraft.tags.TagKey;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.TamableAnimal;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.EntityPositionSource;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.gameevent.PositionSource;
import net.minecraft.world.level.gameevent.vibrations.VibrationSystem;
import org.jetbrains.annotations.Nullable;

import java.util.UUID;

public class PlayerVibration implements VibrationSystem {

    private final Data data;
    private final User user;

    public PlayerVibration(ServerPlayer serverPlayer) {
        this.data = new Data();
        this.user = new VibrationUser(serverPlayer);
    }

    @Override
    public Data getVibrationData() {
        return data;
    }

    @Override
    public User getVibrationUser() {
        return user;
    }

    public static class VibrationUser implements User {

        private final UUID owner;
        private final Level level;
        private final PositionSource positionSource;
        private final LivingEntity living;

        public VibrationUser(LivingEntity entity) {
            this.owner = entity.getUUID();
            this.level = entity.level();
            this.positionSource = new EntityPositionSource(entity, entity.getEyeHeight());
            this.living = entity;
        }

        @Override
        public int getListenerRadius() {
            return 12;
        }

        @Override
        public TagKey<GameEvent> getListenableEvents() {
            return GameEventTags.WARDEN_CAN_LISTEN;
        }

        @Override
        public PositionSource getPositionSource() {
            return positionSource;
        }

        @Override
        public boolean canReceiveVibration(ServerLevel level, BlockPos pos, Holder<GameEvent> event, GameEvent.Context context) {
            if (!living.hasEffect(SDEffects.WARDENS_SENSE)) {
                return false;
            }
            if (context.sourceEntity() instanceof ServerPlayer otherPlayer) {
                return !otherPlayer.is(living);
            }
            if (context.sourceEntity() instanceof TamableAnimal animal) {
                return !animal.hasPassenger((e) -> true);
            }
            return true;
        }

        @Override
        public void onReceiveVibration(ServerLevel level, BlockPos pos, Holder<GameEvent> event,
                                       @Nullable Entity sourceEntity, @Nullable Entity projectileOwner, float distance) {
            if (sourceEntity != null) {
                SDMessages.sendToAllClients(new EntityRenderOutlineMessage(living.getUUID(), sourceEntity.getId()));
            }
            if (projectileOwner != null) {
                SDMessages.sendToAllClients(new EntityRenderOutlineMessage(living.getUUID(), projectileOwner.getId()));
            }
        }
    }
}
