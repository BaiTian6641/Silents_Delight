package com.scouter.silentsdelight.setup;

import com.scouter.silentsdelight.SilentsDelight;
import com.scouter.silentsdelight.items.SDItems;
import com.scouter.silentsdelight.message.EntityRenderOutlineMessage;
import net.minecraft.world.level.block.ComposterBlock;
import net.neoforged.fml.event.lifecycle.FMLCommonSetupEvent;
import net.neoforged.neoforge.network.event.RegisterPayloadHandlersEvent;
import net.neoforged.neoforge.network.registration.PayloadRegistrar;

public class ModSetup {

    public static void commonSetup(FMLCommonSetupEvent event) {
        event.enqueueWork(() -> {
            ComposterBlock.COMPOSTABLES.put(SDItems.SCULK_SENSOR_TENDRIL_ROLL.get(), 0.85F);
            ComposterBlock.COMPOSTABLES.put(SDItems.SCULK_CATALYST_PIE.get(), 1.0F);
        });
    }

    public static void registerPayloads(RegisterPayloadHandlersEvent event) {
        PayloadRegistrar registrar = event.registrar("1.0.0");
        registrar.playToClient(
                EntityRenderOutlineMessage.TYPE,
                EntityRenderOutlineMessage.STREAM_CODEC,
                EntityRenderOutlineMessage::handle
        );
    }
}
