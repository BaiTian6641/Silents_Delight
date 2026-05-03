package com.scouter.silentsdelight.advancements;

import com.scouter.silentsdelight.SilentsDelight;
import net.minecraft.advancements.CriterionTrigger;
import net.minecraft.advancements.critereon.KilledTrigger;
import net.minecraft.core.registries.Registries;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class SDCriteriaTriggers {
    public static final DeferredRegister<CriterionTrigger<?>> TRIGGERS =
            DeferredRegister.create(Registries.TRIGGER_TYPE, SilentsDelight.MODID);

    public static final DeferredHolder<CriterionTrigger<?>, KilledTrigger> KILL_MOB_NEAR_SCULK_CATALYST_PIE =
            TRIGGERS.register("kill_mob_near_sculk_catalyst_pie", KilledTrigger::new);

    public static void register(IEventBus modBus) {
        TRIGGERS.register(modBus);
    }
}
