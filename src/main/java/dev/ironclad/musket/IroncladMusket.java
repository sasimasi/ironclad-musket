package dev.ironclad.musket;

import net.fabricmc.api.ModInitializer;
import net.fabricmc.fabric.api.itemgroup.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.resources.ResourceKey;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class IroncladMusket implements ModInitializer {
    public static final String MOD_ID = "ironclad_musket";

    private static ResourceLocation id(String path) {
        return ResourceLocation.fromNamespaceAndPath(MOD_ID, path);
    }

    private static Item registerItem(String name, Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(BuiltInRegistries.ITEM.key(), id(name));
        Item item = new Item(properties.setId(key));
        Registry.register(BuiltInRegistries.ITEM, key, item);
        return item;
    }

    public static final Item MUSKET = registerItem("musket", new Item.Properties().stacksTo(1).durability(180));
    public static final Item LEAD_BALL = registerItem("lead_ball", new Item.Properties());
    public static final Item POWDER_CHARGE = registerItem("powder_charge", new Item.Properties());

    private static final ResourceKey<CreativeModeTab> TAB_KEY =
            ResourceKey.create(BuiltInRegistries.CREATIVE_MODE_TAB.key(), id("items"));

    private static final CreativeModeTab TAB = FabricCreativeModeTab.builder()
            .icon(() -> new ItemStack(MUSKET))
            .title(Component.translatable("itemGroup.ironclad_musket.items"))
            .displayItems((params, output) -> {
                output.accept(MUSKET);
                output.accept(LEAD_BALL);
                output.accept(POWDER_CHARGE);
            })
            .build();

    @Override
    public void onInitialize() {
        Registry.register(BuiltInRegistries.CREATIVE_MODE_TAB, TAB_KEY, TAB);
    }
}
