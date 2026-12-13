package com.dogukaradeniz.registry;

import com.dogukaradeniz.DoguKaradeniz;
import com.dogukaradeniz.item.InstrumentItem;
import com.dogukaradeniz.item.SoupItem;
import com.dogukaradeniz.item.TeaItem;
import net.minecraft.world.food.FoodProperties;
import net.minecraft.world.item.ArmorItem;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.BowlFoodItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.SwordItem;
import net.minecraft.world.item.Tiers;
import net.minecraft.world.item.UseAnim;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public final class ModItems {
    public static final DeferredRegister<Item> ITEMS = DeferredRegister.create(ForgeRegistries.ITEMS, DoguKaradeniz.MODID);

    private ModItems() {}

    private static Item.Properties props() { return new Item.Properties(); }
    private static FoodProperties food(int nutrition, float saturation) {
        return new FoodProperties.Builder().nutrition(nutrition).saturationMod(saturation).build();
    }
    private static FoodProperties meat(int nutrition, float saturation) {
        return new FoodProperties.Builder().nutrition(nutrition).saturationMod(saturation).meat().build();
    }

    // ---- yiyecekler ----
    public static final RegistryObject<Item> MISIR_EKMEGI = ITEMS.register("misir_ekmegi", () -> new Item(props().food(food(6, 0.6F))));
    public static final RegistryObject<Item> HAMSI = ITEMS.register("hamsi", () -> new Item(props().food(meat(2, 0.1F))));
    public static final RegistryObject<Item> HAMSI_TAVA = ITEMS.register("hamsi_tava", () -> new Item(props().food(meat(6, 0.8F))));
    public static final RegistryObject<Item> HAMSILI_PILAV = ITEMS.register("hamsili_pilav", () -> new BowlFoodItem(props().stacksTo(1).food(food(10, 0.8F))));
    public static final RegistryObject<Item> MUHLAMA = ITEMS.register("muhlama", () -> new BowlFoodItem(props().stacksTo(1).food(food(8, 0.8F))));
    public static final RegistryObject<Item> LAZ_BOREGI = ITEMS.register("laz_boregi", () -> new Item(props().food(food(7, 0.6F))));
    public static final RegistryObject<Item> AKCAABAT_KOFTE = ITEMS.register("akcaabat_kofte", () -> new Item(props().food(meat(8, 0.8F))));
    public static final RegistryObject<Item> KARALAHANA_CORBASI = ITEMS.register("karalahana_corbasi", () -> new SoupItem(props().stacksTo(1).food(food(7, 0.7F))));
    public static final RegistryObject<Item> FINDIK = ITEMS.register("findik", () -> new Item(props().food(food(2, 0.2F))));
    public static final RegistryObject<Item> KAVRULMUS_FINDIK = ITEMS.register("kavrulmus_findik", () -> new Item(props().food(food(3, 0.4F))));

    // ---- cay ----
    public static final RegistryObject<Item> TAZE_CAY_YAPRAGI = ITEMS.register("taze_cay_yapragi", () -> new Item(props()));
    public static final RegistryObject<Item> KURU_CAY = ITEMS.register("kuru_cay", () -> new Item(props()));
    public static final RegistryObject<Item> CAY_BARDAGI = ITEMS.register("cay_bardagi", () -> new Item(props()));
    public static final RegistryObject<Item> RIZE_CAYI = ITEMS.register("rize_cayi",
            () -> new TeaItem(props().stacksTo(1).food(new FoodProperties.Builder().nutrition(2).saturationMod(0.3F).alwaysEat().build())));

    // ---- calgilar (ses sureleri tick cinsinden) ----
    public static final RegistryObject<Item> KEMENCE = ITEMS.register("kemence",
            () -> new InstrumentItem(props().stacksTo(1), ModSounds.KEMENCE_1::get, 125, ModSounds.KEMENCE_2::get, 175, UseAnim.BOW));
    public static final RegistryObject<Item> TULUM = ITEMS.register("tulum",
            () -> new InstrumentItem(props().stacksTo(1), ModSounds.TULUM_1::get, 145, ModSounds.TULUM_2::get, 160, UseAnim.TOOT_HORN));
    public static final RegistryObject<Item> ZURNA = ITEMS.register("zurna",
            () -> new InstrumentItem(props().stacksTo(1), ModSounds.ZURNA_1::get, 110, ModSounds.ZURNA_2::get, 130, UseAnim.TOOT_HORN));
    public static final RegistryObject<Item> DAVUL = ITEMS.register("davul",
            () -> new InstrumentItem(props().stacksTo(1), ModSounds.DAVUL_1::get, 155, ModSounds.DAVUL_2::get, 145, UseAnim.BRUSH));
    public static final RegistryObject<Item> KAVAL = ITEMS.register("kaval",
            () -> new InstrumentItem(props().stacksTo(1), ModSounds.KAVAL_1::get, 165, ModSounds.KAVAL_2::get, 160, UseAnim.TOOT_HORN));

    // ---- silah ----
    public static final RegistryObject<Item> KAMA = ITEMS.register("kama", () -> new SwordItem(Tiers.IRON, 1, -1.6F, props()));

    // ---- kiyafetler ----
    public static final RegistryObject<Item> KASKET = ITEMS.register("kasket", () -> new ArmorItem(ModArmorMaterials.HORON, ArmorItem.Type.HELMET, props()));
    public static final RegistryObject<Item> HORON_YELEGI = ITEMS.register("horon_yelegi", () -> new ArmorItem(ModArmorMaterials.HORON, ArmorItem.Type.CHESTPLATE, props()));
    public static final RegistryObject<Item> SALVAR = ITEMS.register("salvar", () -> new ArmorItem(ModArmorMaterials.HORON, ArmorItem.Type.LEGGINGS, props()));
    public static final RegistryObject<Item> CARIK = ITEMS.register("carik", () -> new ArmorItem(ModArmorMaterials.HORON, ArmorItem.Type.BOOTS, props()));
    public static final RegistryObject<Item> HEMSIN_BASORTUSU = ITEMS.register("hemsin_basortusu", () -> new ArmorItem(ModArmorMaterials.HEMSIN, ArmorItem.Type.HELMET, props()));
    public static final RegistryObject<Item> HEMSIN_ENTARISI = ITEMS.register("hemsin_entarisi", () -> new ArmorItem(ModArmorMaterials.HEMSIN, ArmorItem.Type.CHESTPLATE, props()));

    // ---- blok esyalari ----
    public static final RegistryObject<Item> CAY_CALISI = ITEMS.register("cay_calisi", () -> new BlockItem(ModBlocks.CAY_CALISI.get(), props()));
    public static final RegistryObject<Item> FINDIK_CALISI = ITEMS.register("findik_calisi", () -> new BlockItem(ModBlocks.FINDIK_CALISI.get(), props()));
    public static final RegistryObject<Item> SEMAVER = ITEMS.register("semaver", () -> new BlockItem(ModBlocks.SEMAVER.get(), props()));
}
