package com.tecladosratones.block;

import com.mojang.serialization.MapCodec;
import net.minecraft.world.level.block.Block;

/** Teclado: plano (3 px de alto), pulso corto de 4 ticks. */
public class KeyboardBlock extends ClickBlock {
    public static final MapCodec<KeyboardBlock> CODEC = simpleCodec(KeyboardBlock::new);

    public KeyboardBlock(Properties properties) {
        super(properties,
                Block.box(0, 0, 3, 16, 3, 13),
                Block.box(3, 0, 0, 13, 3, 16),
                4, 1.6F);
    }

    @Override
    protected MapCodec<? extends ClickBlock> codec() {
        return CODEC;
    }
}
