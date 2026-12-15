package com.tecladosratones.block;

import net.minecraft.world.level.block.Block;

/** Teclado: 6 x 4 px, 1 de alto. Pulso corto de 4 ticks. */
public class KeyboardBlock extends ClickBlock {
    public KeyboardBlock(Properties properties) {
        super(properties,
                Block.box(5, 0, 6, 11, 1, 10),
                Block.box(6, 0, 5, 10, 1, 11),
                4, 1.6F);
    }
}
