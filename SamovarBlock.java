package com.dogukaradeniz.block;

import com.dogukaradeniz.DoguKaradeniz;
import com.dogukaradeniz.registry.ModItems;
import net.minecraft.core.BlockPos;
import net.minecraft.network.chat.Component;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.level.BlockGetter;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.phys.BlockHitResult;
import net.minecraft.world.phys.shapes.CollisionContext;
import net.minecraft.world.phys.shapes.VoxelShape;

/** Semaver: bos cay bardagiyla sag tik + envanterde kuru cay = Rize cayi. */
public class SamovarBlock extends Block {
    private static final VoxelShape SHAPE = Block.box(1, 0, 1, 15, 16, 15);

    public SamovarBlock(Properties properties) {
        super(properties);
    }

    @Override
    public VoxelShape getShape(BlockState state, BlockGetter level, BlockPos pos, CollisionContext context) {
        return SHAPE;
    }

    @Override
    public InteractionResult use(BlockState state, Level level, BlockPos pos, Player player,
                                 InteractionHand hand, BlockHitResult hit) {
        ItemStack held = player.getItemInHand(hand);
        if (!held.is(ModItems.CAY_BARDAGI.get())) {
            if (!level.isClientSide()) {
                player.displayClientMessage(Component.translatable("message." + DoguKaradeniz.MODID + ".semaver_needs_cup"), true);
            }
            return InteractionResult.sidedSuccess(level.isClientSide());
        }
        Inventory inv = player.getInventory();
        int slot = -1;
        for (int i = 0; i < inv.getContainerSize(); i++) {
            if (inv.getItem(i).is(ModItems.KURU_CAY.get())) {
                slot = i;
                break;
            }
        }
        if (slot < 0) {
            if (!level.isClientSide()) {
                player.displayClientMessage(Component.translatable("message." + DoguKaradeniz.MODID + ".semaver_needs_tea"), true);
            }
            return InteractionResult.sidedSuccess(level.isClientSide());
        }
        if (!level.isClientSide()) {
            boolean creative = player.getAbilities().instabuild;
            if (!creative) {
                inv.getItem(slot).shrink(1);
                held.shrink(1);
            }
            ItemStack tea = new ItemStack(ModItems.RIZE_CAYI.get());
            if (!creative && held.isEmpty()) {
                player.setItemInHand(hand, tea);
            } else if (!player.getInventory().add(tea)) {
                player.drop(tea, false);
            }
            level.playSound(null, pos, SoundEvents.BREWING_STAND_BREW, SoundSource.BLOCKS, 0.8F, 1.2F);
        }
        return InteractionResult.sidedSuccess(level.isClientSide());
    }
}
