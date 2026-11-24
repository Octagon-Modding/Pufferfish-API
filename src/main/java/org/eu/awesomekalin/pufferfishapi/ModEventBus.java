package org.eu.awesomekalin.pufferfishapi;

import net.neoforged.bus.api.SubscribeEvent;
import net.neoforged.fml.common.EventBusSubscriber;
import net.neoforged.neoforge.data.event.GatherDataEvent;
import org.eu.awesomekalin.pufferfishapi.util.datagen.tags.BlockTagRegisterHelper;

@EventBusSubscriber(modid = PufferfishAPI.MODID)
public class ModEventBus {

    @SubscribeEvent
    public static void gatherData(GatherDataEvent.Client event) {
        for (var iRef = new Object() {
            int i = 0;
        }; iRef.i < BlockTagRegisterHelper.BLOCK_TAGS_TO_REGISTER.size(); iRef.i++) {
            event.createProvider((output, lookupProvider) -> new BlockTagRegisterHelper(output, lookupProvider, iRef.i));
        }
    }
}
