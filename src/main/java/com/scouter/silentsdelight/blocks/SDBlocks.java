package com.scouter.silentsdelight.blocks;

import com.scouter.silentsdelight.SilentsDelight;
import com.scouter.silentsdelight.items.SDItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.neoforged.neoforge.registries.DeferredBlock;
import net.neoforged.neoforge.registries.DeferredRegister;

import java.util.function.Supplier;

public class SDBlocks {
    public static final DeferredRegister.Blocks BLOCKS =
            DeferredRegister.createBlocks(SilentsDelight.MODID);

    public static final DeferredBlock<SculkCatalystPie> SCULK_CATALYST_PIE = BLOCKS.register("sculk_catalyst_pie",
            () -> new SculkCatalystPie(
                    BlockBehaviour.Properties.ofFullCopy(Blocks.CAKE).mapColor(MapColor.COLOR_BLACK),
                    (Supplier<Item>) () -> SDItems.SCULK_CATALYST_PIE_SLICE.get()));

    public static final DeferredBlock<WardenHeartBlock> PLATED_WARDEN_HEART = BLOCKS.register("plated_warden_heart",
            () -> new WardenHeartBlock(
                    BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_BLACK).sound(SoundType.WOOL).strength(0.5F),
                    (Supplier<Item>) () -> SDItems.PLATE_OF_WARDEN_HEART.get(),
                    true));
}
