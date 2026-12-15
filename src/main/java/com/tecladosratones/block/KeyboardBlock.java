package com.tecladosratones.block;

import net.minecraft.world.level.block.Block;

/** Teclado: 16 x 6 px, 2 de alto, con teclas RGB. Pulso corto de 4 ticks. */
public class KeyboardBlock extends ClickBlock {
    public KeyboardBlock(Properties properties) {
        super(properties,
                Block.box(0, 0, 5, 16, 2, 11),
                Block.box(5, 0, 0, 11, 2, 16),
                4, 1.6F);
    }
}
