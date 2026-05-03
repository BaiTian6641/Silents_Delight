package com.scouter.silentsdelight.effects;

import com.scouter.silentsdelight.SilentsDelight;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.effect.MobEffect;
import net.minecraft.world.effect.MobEffectCategory;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class SDEffects {
    public static final DeferredRegister<MobEffect> MOB_EFFECTS =
            DeferredRegister.create(Registries.MOB_EFFECT, SilentsDelight.MODID);

    public static final DeferredHolder<MobEffect, MobEffect> WARDENS_SENSE =
            MOB_EFFECTS.register("warden_sense",
                    () -> new WardenSenseEffect(MobEffectCategory.BENEFICIAL, 0x009295));
}
