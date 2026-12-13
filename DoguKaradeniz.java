package com.dogukaradeniz;

import com.dogukaradeniz.registry.ModBlocks;
import com.dogukaradeniz.registry.ModItems;
import com.dogukaradeniz.registry.ModSounds;
import com.dogukaradeniz.registry.ModTabs;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;

@Mod(DoguKaradeniz.MODID)
public class DoguKaradeniz {
    public static final String MODID = "dogukaradeniz";

    public DoguKaradeniz() {
        IEventBus bus = FMLJavaModLoadingContext.get().getModEventBus();
        ModBlocks.BLOCKS.register(bus);
        ModItems.ITEMS.register(bus);
        ModSounds.SOUNDS.register(bus);
        ModTabs.TABS.register(bus);
    }
}
