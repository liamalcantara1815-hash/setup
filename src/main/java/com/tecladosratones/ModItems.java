package com.tecladosratones;

import com.tecladosratones.item.ClickItem;
import net.fabricmc.fabric.api.creativetab.v1.FabricCreativeModeTab;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;

public final class ModItems {
    public static final Item KEYCAP = register("keycap", new Item.Properties());
    public static final Item KEYBOARD = register("keyboard", new Item.Properties().stacksTo(1), 1.5F);
    public static final Item MOUSE = register("mouse", new Item.Properties().stacksTo(1), 1.0F);

    public static final CreativeModeTab TAB = Registry.register(
            BuiltInRegistries.CREATIVE_MODE_TAB,
            TecladosRatones.id("main"),
            FabricCreativeModeTab.builder()
                    .title(Component.translatable("itemGroup." + TecladosRatones.MOD_ID + ".main"))
                    .icon(() -> new ItemStack(KEYBOARD))
                    .displayItems((parameters, output) -> {
                        output.accept(KEYCAP);
                        output.accept(KEYBOARD);
                        output.accept(MOUSE);
                        output.accept(ModBlocks.KEYBOARD_BLOCK);
                        output.accept(ModBlocks.MOUSE_BLOCK);
                    })
                    .build());

    private ModItems() {
    }

    private static Item register(String name, Item.Properties properties) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, TecladosRatones.id(name));
        return Registry.register(BuiltInRegistries.ITEM, key, new Item(properties.setId(key)));
    }

    private static Item register(String name, Item.Properties properties, float pitch) {
        ResourceKey<Item> key = ResourceKey.create(Registries.ITEM, TecladosRatones.id(name));
        return Registry.register(BuiltInRegistries.ITEM, key, new ClickItem(properties.setId(key), pitch));
    }

    /** Fuerza la carga de la clase (y con ella el registro de los ítems). */
    public static void init() {
    }
}
