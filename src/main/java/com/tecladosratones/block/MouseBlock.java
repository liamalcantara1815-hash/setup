package com.tecladosratones.block;

import net.minecraft.world.level.block.Block;

/** Ratón: 3 x 4 px, 2 de alto, igual de fino que el teclado. Pulso de 20 ticks (1 segundo). */
public class MouseBlock extends ClickBlock {
    public MouseBlock(Properties properties) {
        super(properties,
                Block.box(6.5, 0, 6, 9.5, 2, 10),
                Block.box(6, 0, 6.5, 10, 2, 9.5),
                20, 1.0F);
    }
}
