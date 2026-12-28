package com.wolfbeag;

import com.mojang.brigadier.CommandDispatcher;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;

public class Puca_amulet extends Item {
    public Puca_amulet(Properties properties) {
        super(properties);
    }

    @Override
    public InteractionResult use(Level level, Player user, InteractionHand hand) {
        if (level.isClientSide()){
            return InteractionResult.PASS;
        }
        new CommandDispatcher<Player>().execute("/attribute @s minecraft:scale base set 0.25", );
    }
}
