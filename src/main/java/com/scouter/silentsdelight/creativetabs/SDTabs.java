package com.scouter.silentsdelight.creativetabs;

import com.scouter.silentsdelight.SilentsDelight;
import com.scouter.silentsdelight.items.SDItems;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;
import net.neoforged.neoforge.registries.DeferredHolder;
import net.neoforged.neoforge.registries.DeferredRegister;

public class SDTabs {
    public static final DeferredRegister<CreativeModeTab> TABS =
            DeferredRegister.create(Registries.CREATIVE_MODE_TAB, SilentsDelight.MODID);

    public static final DeferredHolder<CreativeModeTab, CreativeModeTab> SD_TAB = TABS.register("silentsdelight",
            () -> CreativeModeTab.builder()
                    .withTabsBefore(CreativeModeTabs.SPAWN_EGGS)
                    .title(Component.translatable("itemGroup.silentsdelight"))
                    .icon(() -> new ItemStack(Items.SOUL_SAND))
                    .displayItems((params, output) -> {
                        for (DeferredHolder<Item, ? extends Item> item : SDItems.ITEMS.getEntries()) {
                            output.accept(item.get());
                        }
                    })
                    .build());
}
