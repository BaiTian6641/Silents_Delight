package com.scouter.silentsdelight.blocks;

import com.scouter.silentsdelight.SilentsDelight;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.level.block.entity.BlockEntityType;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class SDBlockEntities {
    public static final DeferredRegister<BlockEntityType<?>> BLOCK_ENTITY =
            DeferredRegister.create(Registries.BLOCK_ENTITY_TYPE, SilentsDelight.MODID);

    public static final DeferredHolder<BlockEntityType<?>, BlockEntityType<SculkCatalystPieEntity>> CATALYST_PIE =
            BLOCK_ENTITY.register("catalyst_pie",
                    () -> BlockEntityType.Builder.of(SculkCatalystPieEntity::new, SDBlocks.SCULK_CATALYST_PIE.get()).build(null));
}
