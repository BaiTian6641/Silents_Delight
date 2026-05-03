package com.scouter.silentsdelight.mixin;

import com.mojang.authlib.GameProfile;
import com.mojang.logging.LogUtils;
import com.mojang.serialization.Dynamic;
import com.scouter.silentsdelight.player.PlayerVibration;
import net.minecraft.core.BlockPos;
import net.minecraft.nbt.CompoundTag;
import net.minecraft.nbt.NbtOps;
import net.minecraft.nbt.Tag;
import net.minecraft.server.MinecraftServer;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.DynamicGameEventListener;
import net.minecraft.world.level.gameevent.vibrations.VibrationSystem;
import org.slf4j.Logger;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import java.util.function.BiConsumer;

@Mixin(ServerPlayer.class)
public abstract class PlayerMixin extends Player implements VibrationSystem {

    private static final Logger LOGGER = LogUtils.getLogger();

    @org.spongepowered.asm.mixin.Unique
    public DynamicGameEventListener<Listener> silentsdelight$dynamicGameEventListener;
    @org.spongepowered.asm.mixin.Unique
    private User silentsdelight$vibrationUser;
    @org.spongepowered.asm.mixin.Unique
    private Data silentsdelight$vibrationData;

    public PlayerMixin(Level level, BlockPos pos, float yRot, GameProfile gameProfile) {
        super(level, pos, yRot, gameProfile);
    }

    @Inject(at = @At("TAIL"), method = "<init>")
    private void silentsdelight$addVibrationListener(MinecraftServer server, ServerLevel level, GameProfile profile,
                                                    net.minecraft.server.level.ClientInformation clientInfo, CallbackInfo ci) {
        ServerPlayer entity = (ServerPlayer) (Object) this;
        this.silentsdelight$vibrationData = new Data();
        this.silentsdelight$vibrationUser = new PlayerVibration.VibrationUser(entity);
        this.silentsdelight$dynamicGameEventListener = new DynamicGameEventListener<>(new Listener(this));
    }

    @Inject(at = @At("TAIL"), method = "addAdditionalSaveData")
    public void silentsdelight$addAdditionalSaveData(CompoundTag compound, CallbackInfo ci) {
        if (this.silentsdelight$vibrationData == null) return;
        Data.CODEC.encodeStart(NbtOps.INSTANCE, this.silentsdelight$vibrationData)
                .resultOrPartial(LOGGER::error)
                .ifPresent(tag -> compound.put("silentsdelight_listener", (Tag) tag));
    }

    @Inject(at = @At("TAIL"), method = "readAdditionalSaveData")
    public void silentsdelight$readAdditionalSaveData(CompoundTag compound, CallbackInfo ci) {
        if (compound.contains("silentsdelight_listener", 10)) {
            Data.CODEC.parse(new Dynamic<>(NbtOps.INSTANCE, compound.getCompound("silentsdelight_listener")))
                    .resultOrPartial(LOGGER::error)
                    .ifPresent(data -> this.silentsdelight$vibrationData = data);
        }
    }

    @Override
    public Data getVibrationData() {
        return this.silentsdelight$vibrationData;
    }

    @Override
    public User getVibrationUser() {
        return this.silentsdelight$vibrationUser;
    }

    @Inject(at = @At("TAIL"), method = "tick")
    public void silentsdelight$tick(CallbackInfo ci) {
        if (this.silentsdelight$vibrationData != null
                && this.silentsdelight$vibrationUser != null
                && this.level() instanceof ServerLevel serverLevel) {
            Ticker.tick(serverLevel, this.silentsdelight$vibrationData, this.silentsdelight$vibrationUser);
        }
    }

    @Override
    public void updateDynamicGameEventListener(BiConsumer<DynamicGameEventListener<?>, ServerLevel> consumer) {
        if (this.silentsdelight$dynamicGameEventListener != null && level() instanceof ServerLevel serverLevel) {
            consumer.accept(this.silentsdelight$dynamicGameEventListener, serverLevel);
        }
    }
}
