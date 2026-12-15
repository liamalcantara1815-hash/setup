package com.tecladosratones.item;

import net.minecraft.sounds.SoundEvents;
import net.minecraft.sounds.SoundSource;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

/** Ítem que hace "clic" al usarlo (clic derecho). Cambia el tono según el aparato. */
public class ClickItem extends Item {
    private final float pitch;

    public ClickItem(Properties properties, float pitch) {
        super(properties);
        this.pitch = pitch;
    }

    @Override
    public InteractionResult use(Level level, Player player, InteractionHand hand) {
        level.playSound(null, player.getX(), player.getY(), player.getZ(),
                SoundEvents.STONE_BUTTON_CLICK_ON, SoundSource.PLAYERS, 0.6F, pitch);
        return InteractionResult.SUCCESS;
    }
}
