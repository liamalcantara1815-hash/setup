package com.tecladosratones.block;

import net.minecraft.world.level.block.Block;

/** Ratón: pequeño (4 px de alto), pulso más largo de 20 ticks (1 segundo). */
public class MouseBlock extends ClickBlock {
    public MouseBlock(Properties properties) {
        super(properties,
                Block.box(4, 0, 3, 12, 4, 13),
                Block.box(3, 0, 4, 13, 4, 12),
                20, 1.0F);
    }
}
