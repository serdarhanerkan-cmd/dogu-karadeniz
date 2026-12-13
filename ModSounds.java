package com.dogukaradeniz.registry;

import com.dogukaradeniz.DoguKaradeniz;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.sounds.SoundEvent;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModSounds {
    public static final DeferredRegister<SoundEvent> SOUNDS =
            DeferredRegister.create(ForgeRegistries.SOUND_EVENTS, DoguKaradeniz.MODID);

    public static final RegistryObject<SoundEvent> KEMENCE_1 = reg("kemence_1");
    public static final RegistryObject<SoundEvent> KEMENCE_2 = reg("kemence_2");
    public static final RegistryObject<SoundEvent> TULUM_1 = reg("tulum_1");
    public static final RegistryObject<SoundEvent> TULUM_2 = reg("tulum_2");
    public static final RegistryObject<SoundEvent> ZURNA_1 = reg("zurna_1");
    public static final RegistryObject<SoundEvent> ZURNA_2 = reg("zurna_2");
    public static final RegistryObject<SoundEvent> DAVUL_1 = reg("davul_1");
    public static final RegistryObject<SoundEvent> DAVUL_2 = reg("davul_2");
    public static final RegistryObject<SoundEvent> KAVAL_1 = reg("kaval_1");
    public static final RegistryObject<SoundEvent> KAVAL_2 = reg("kaval_2");

    private ModSounds() {}

    private static RegistryObject<SoundEvent> reg(String name) {
        return SOUNDS.register(name,
                () -> SoundEvent.createVariableRangeEvent(new ResourceLocation(DoguKaradeniz.MODID, name)));
    }
}
