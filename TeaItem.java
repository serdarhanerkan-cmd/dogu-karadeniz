package com.dogukaradeniz.item;

import com.dogukaradeniz.registry.ModItems;
import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundEvents;
import net.minecraft.world.effect.MobEffectInstance;
import net.minecraft.world.effect.MobEffects;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;

/** Rize cayi: icince hiz + acele verir, bardak geri doner. */
public class TeaItem extends Item {
    public TeaItem(Properties properties) {
        super(properties);
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return UseAnim.DRINK;
    }

    @Override
    public SoundEvent getDrinkingSound() {
        return SoundEvents.GENERIC_DRINK;
    }

    @Override
    public SoundEvent getEatingSound() {
        return SoundEvents.GENERIC_DRINK;
    }

    @Override
    public ItemStack finishUsingItem(ItemStack stack, Level level, LivingEntity entity) {
        ItemStack result = super.finishUsingItem(stack, level, entity);
        if (!level.isClientSide()) {
            entity.addEffect(new MobEffectInstance(MobEffects.MOVEMENT_SPEED, 1800, 0));
            entity.addEffect(new MobEffectInstance(MobEffects.DIG_SPEED, 1800, 0));
        }
        if (entity instanceof Player player) {
            if (player.getAbilities().instabuild) return result;
            ItemStack cup = new ItemStack(ModItems.CAY_BARDAGI.get());
            if (result.isEmpty()) return cup;
            if (!player.getInventory().add(cup)) player.drop(cup, false);
        }
        return result;
    }
}
