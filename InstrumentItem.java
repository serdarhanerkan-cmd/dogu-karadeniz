package com.dogukaradeniz.item;

import net.minecraft.sounds.SoundEvent;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResultHolder;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.UseAnim;
import net.minecraft.world.level.Level;
import net.minecraft.world.level.gameevent.GameEvent;

import java.util.function.Supplier;

/** Sag tik: birinci hava, egilerek (shift) sag tik: ikinci hava. Ses sunucuda calinir, yakindaki herkes duyar. */
public class InstrumentItem extends Item {
    private final Supplier<SoundEvent> first;
    private final int firstTicks;
    private final Supplier<SoundEvent> second;
    private final int secondTicks;
    private final UseAnim animation;

    public InstrumentItem(Properties properties, Supplier<SoundEvent> first, int firstTicks,
                          Supplier<SoundEvent> second, int secondTicks, UseAnim animation) {
        super(properties);
        this.first = first;
        this.firstTicks = firstTicks;
        this.second = second;
        this.secondTicks = secondTicks;
        this.animation = animation;
    }

    @Override
    public InteractionResultHolder<ItemStack> use(Level level, Player player, InteractionHand hand) {
        ItemStack stack = player.getItemInHand(hand);
        boolean alt = player.isShiftKeyDown();
        if (!level.isClientSide()) {
            SoundEvent sound = (alt ? second : first).get();
            level.playSound(null, player.getX(), player.getY(), player.getZ(), sound, SoundSource.PLAYERS, 3.0F, 1.0F);
            level.gameEvent(player, GameEvent.INSTRUMENT_PLAY, player.position());
        }
        player.getCooldowns().addCooldown(this, alt ? secondTicks : firstTicks);
        player.startUsingItem(hand);
        return InteractionResultHolder.consume(stack);
    }

    @Override
    public UseAnim getUseAnimation(ItemStack stack) {
        return animation;
    }

    @Override
    public int getUseDuration(ItemStack stack) {
        return 100;
    }
}
