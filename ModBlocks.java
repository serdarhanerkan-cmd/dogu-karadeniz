package com.dogukaradeniz.registry;

import com.dogukaradeniz.DoguKaradeniz;
import com.dogukaradeniz.block.CropBushBlock;
import com.dogukaradeniz.block.SamovarBlock;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;
import net.minecraft.world.level.material.MapColor;
import net.minecraft.world.level.material.PushReaction;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS = DeferredRegister.create(ForgeRegistries.BLOCKS, DoguKaradeniz.MODID);

    public static final RegistryObject<Block> CAY_CALISI = BLOCKS.register("cay_calisi",
            () -> new CropBushBlock(bush(), () -> ModItems.TAZE_CAY_YAPRAGI.get(), 1, 3));
    public static final RegistryObject<Block> FINDIK_CALISI = BLOCKS.register("findik_calisi",
            () -> new CropBushBlock(bush(), () -> ModItems.FINDIK.get(), 1, 3));
    public static final RegistryObject<Block> SEMAVER = BLOCKS.register("semaver",
            () -> new SamovarBlock(BlockBehaviour.Properties.of().mapColor(MapColor.COLOR_ORANGE)
                    .strength(2.0F, 4.0F).sound(SoundType.COPPER).noOcclusion()));

    private ModBlocks() {}

    private static BlockBehaviour.Properties bush() {
        return BlockBehaviour.Properties.of().mapColor(MapColor.PLANT).noCollission().randomTicks().instabreak()
                .sound(SoundType.SWEET_BERRY_BUSH).pushReaction(PushReaction.DESTROY).noOcclusion();
    }
}
