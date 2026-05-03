package com.scouter.silentsdelight.blocks;

import com.scouter.silentsdelight.advancements.SDCriteriaTriggers;
import net.minecraft.core.BlockPos;
import net.minecraft.core.particles.ParticleTypes;
import net.minecraft.server.level.ServerLevel;
import net.minecraft.server.level.ServerPlayer;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.util.RandomSource;
import net.minecraft.world.damagesource.DamageSource;
import net.minecraft.world.entity.Entity;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.gameevent.BlockPositionSource;
import net.minecraft.world.level.gameevent.GameEvent;
import net.minecraft.world.level.gameevent.GameEventListener;
import net.minecraft.world.level.gameevent.PositionSource;
import net.minecraft.world.phys.Vec3;
import vectorwing.farmersdelight.common.block.PieBlock;

public class SculkCatalystPieEntity extends BlockEntity implements GameEventListener.Provider<SculkCatalystPieEntity.CatalystListener> {

    private final CatalystListener catalystListener;

    public SculkCatalystPieEntity(BlockPos pos, BlockState blockState) {
        super(SDBlockEntities.CATALYST_PIE.get(), pos, blockState);
        this.catalystListener = new CatalystListener(blockState, new BlockPositionSource(pos));
    }

    @Override
    public CatalystListener getListener() {
        return this.catalystListener;
    }

    public static class CatalystListener implements GameEventListener {
        private final BlockState blockState;
        private final PositionSource positionSource;

        public CatalystListener(BlockState blockState, PositionSource positionSource) {
            this.blockState = blockState;
            this.positionSource = positionSource;
        }

        @Override
        public PositionSource getListenerSource() {
            return this.positionSource;
        }

        @Override
        public int getListenerRadius() {
            return 8;
        }

        @Override
        public GameEventListener.DeliveryMode getDeliveryMode() {
            return GameEventListener.DeliveryMode.BY_DISTANCE;
        }

        @Override
        public boolean handleGameEvent(ServerLevel level, net.minecraft.core.Holder<GameEvent> event, GameEvent.Context context, Vec3 pos) {
            if (event == GameEvent.ENTITY_DIE) {
                if (context.sourceEntity() instanceof LivingEntity livingEntity) {
                    if (!livingEntity.wasExperienceConsumed()) {
                        int reward = livingEntity.getExperienceReward(level, livingEntity.getLastHurtByMob());
                        if (livingEntity.shouldDropExperience() && reward > 0) {
                            this.tryAwardItSpreadsAdvancement(level, livingEntity);
                        }
                        livingEntity.skipDropExperience();
                        this.positionSource.getPosition(level).ifPresent(vec -> {
                            this.bloom(level, BlockPos.containing(vec), this.blockState, level.getRandom());
                        });
                    }
                    return true;
                }
            }
            return false;
        }

        private void bloom(ServerLevel level, BlockPos pos, BlockState state, RandomSource random) {
            safelyUpdate(level, pos, level.getBlockState(pos));
            level.sendParticles(ParticleTypes.SCULK_SOUL, pos.getX() + 0.5D, pos.getY() + 0.15D, pos.getZ() + 0.5D, 2, 0.2D, 0.0D, 0.2D, 0.0D);
            level.playSound(null, pos, SoundEvents.SCULK_CATALYST_BLOOM, SoundSource.BLOCKS, 2.0F, 0.6F + random.nextFloat() * 0.4F);
        }

        private void safelyUpdate(ServerLevel level, BlockPos pos, BlockState state) {
            if (state.hasProperty(PieBlock.BITES)) {
                int max = PieBlock.BITES.getPossibleValues().size();
                int current = state.getValue(PieBlock.BITES);
                if (current < max && current > 0) {
                    level.setBlock(pos, state.setValue(PieBlock.BITES, current - 1), 3);
                }
            }
        }

        private void tryAwardItSpreadsAdvancement(Level level, LivingEntity entity) {
            LivingEntity attacker = entity.getLastHurtByMob();
            if (attacker instanceof ServerPlayer serverPlayer) {
                DamageSource damageSource = entity.getLastDamageSource() == null
                        ? level.damageSources().playerAttack(serverPlayer)
                        : entity.getLastDamageSource();
                SDCriteriaTriggers.KILL_MOB_NEAR_SCULK_CATALYST_PIE.get().trigger(serverPlayer, entity, damageSource);
            }
        }
    }
}
