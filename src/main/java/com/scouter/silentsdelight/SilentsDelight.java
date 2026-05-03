package com.scouter.silentsdelight;

import com.mojang.logging.LogUtils;
import com.scouter.silentsdelight.advancements.SDCriteriaTriggers;
import com.scouter.silentsdelight.blocks.SDBlockEntities;
import com.scouter.silentsdelight.blocks.SDBlocks;
import com.scouter.silentsdelight.creativetabs.SDTabs;
import com.scouter.silentsdelight.effects.SDEffects;
import com.scouter.silentsdelight.items.SDItems;
import com.scouter.silentsdelight.setup.ModSetup;
import net.minecraft.resources.ResourceLocation;
import net.neoforged.bus.api.IEventBus;
import net.neoforged.fml.common.Mod;
import org.slf4j.Logger;

import java.util.Locale;

@Mod(SilentsDelight.MODID)
public class SilentsDelight {
    public static final String MODID = "silentsdelight";
    public static final Logger LOGGER = LogUtils.getLogger();

    public SilentsDelight(IEventBus modBus) {
        SDBlocks.BLOCKS.register(modBus);
        SDBlockEntities.BLOCK_ENTITY.register(modBus);
        SDItems.ITEMS.register(modBus);
        SDTabs.TABS.register(modBus);
        SDEffects.MOB_EFFECTS.register(modBus);
        SDCriteriaTriggers.register(modBus);

        modBus.addListener(ModSetup::commonSetup);
        modBus.addListener(ModSetup::registerPayloads);
    }

    public static ResourceLocation prefix(String name) {
        return ResourceLocation.fromNamespaceAndPath(MODID, name.toLowerCase(Locale.ROOT));
    }
}
