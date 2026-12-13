package com.dogukaradeniz.client;

import com.dogukaradeniz.DoguKaradeniz;
import net.minecraft.ChatFormatting;
import net.minecraft.client.resources.language.I18n;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.event.entity.player.ItemTooltipEvent;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;

/** Bu moddaki esyalara aciklama satiri ekler. */
@Mod.EventBusSubscriber(modid = DoguKaradeniz.MODID, value = Dist.CLIENT)
public final class ClientEvents {
    private ClientEvents() {}

    @SubscribeEvent
    public static void onTooltip(ItemTooltipEvent event) {
        ResourceLocation id = ForgeRegistries.ITEMS.getKey(event.getItemStack().getItem());
        if (id == null || !DoguKaradeniz.MODID.equals(id.getNamespace())) return;
        String key = "item." + DoguKaradeniz.MODID + "." + id.getPath() + ".desc";
        if (I18n.exists(key) && !event.getToolTip().isEmpty()) {
            event.getToolTip().add(1, Component.translatable(key).withStyle(ChatFormatting.GRAY));
        }
    }
}
