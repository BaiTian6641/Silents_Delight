package com.scouter.silentsdelight.blocks;

import net.minecraft.core.BlockPos;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.EntityBlock;
import net.minecraft.world.level.block.RenderShape;
import net.minecraft.world.level.block.entity.BlockEntity;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.block.state.BlockState;
import org.jetbrains.annotations.Nullable;
import vectorwing.farmersdelight.common.block.PieBlock;

import java.util.function.Supplier;

/**
 * Sculk Catalyst Pie — extends Farmer's Delight {@link PieBlock} to reuse the bite/cut
 * interaction. Additionally hosts a {@link SculkCatalystPieEntity} that listens for entity
 * deaths, drains XP, and blooms the pie (reducing the BITES count) like a vanilla Sculk Catalyst.
 */
public class SculkCatalystPie extends PieBlock implements EntityBlock {

    public SculkCatalystPie(BlockBehaviour.Properties properties, Supplier<Item> pieSlice) {
        super(properties, pieSlice);
    }

    @Nullable
    @Override
    public BlockEntity newBlockEntity(BlockPos pos, BlockState state) {
        return new SculkCatalystPieEntity(pos, state);
    }

    @Override
    protected RenderShape getRenderShape(BlockState state) {
        return RenderShape.MODEL;
    }
}
