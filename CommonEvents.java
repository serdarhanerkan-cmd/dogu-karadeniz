package com.dogukaradeniz.events;

import com.dogukaradeniz.DoguKaradeniz;
import com.dogukaradeniz.registry.ModItems;
import net.minecraft.world.item.ItemStack;
import net.minecraftforge.event.entity.player.ItemFishedEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;

/** Balik tutarken ara sira ek olarak hamsi cikar (vanilla ganimetlere dokunmaz). */
@Mod.EventBusSubscriber(modid = DoguKaradeniz.MODID)
public final class CommonEvents {
    private CommonEvents() {}

    @SubscribeEvent
    public static void onFished(ItemFishedEvent event) {
        if (event.getEntity().level().random.nextFloat() < 0.2F) {
            event.getDrops().add(new ItemStack(ModItems.HAMSI.get()));
        }
    }
}
