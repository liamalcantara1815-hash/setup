package com.tecladosratones;

import com.tecladosratones.block.KeyboardBlock;
import com.tecladosratones.block.MouseBlock;
import java.util.function.Function;
import net.minecraft.core.Registry;
import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.SoundType;
import net.minecraft.world.level.block.state.BlockBehaviour;

public final class ModBlocks {
    public static final Block KEYBOARD_BLOCK = register("keyboard_block", KeyboardBlock::new,
            BlockBehaviour.Properties.of().strength(0.6F).sound(SoundType.STONE).noOcclusion());

    public static final Block MOUSE_BLOCK = register("mouse_block", MouseBlock::new,
            BlockBehaviour.Properties.of().strength(0.6F).sound(SoundType.STONE).noOcclusion());

    private ModBlocks() {
    }

    private static Block register(String name, Function<BlockBehaviour.Properties, Block> factory,
                                  BlockBehaviour.Properties properties) {
        ResourceKey<Block> blockKey = ResourceKey.create(Registries.BLOCK, TecladosRatones.id(name));
        Block block = Registry.register(BuiltInRegistries.BLOCK, blockKey, factory.apply(properties.setId(blockKey)));

        ResourceKey<Item> itemKey = ResourceKey.create(Registries.ITEM, TecladosRatones.id(name));
        Registry.register(BuiltInRegistries.ITEM, itemKey,
                new BlockItem(block, new Item.Properties().useBlockDescriptionPrefix().setId(itemKey)));
        return block;
    }

    /** Fuerza la carga de la clase (y con ella el registro de los bloques). */
    public static void init() {
    }
}
