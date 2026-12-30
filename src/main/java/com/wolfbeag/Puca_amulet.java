package com.wolfbeag;

import net.minecraft.world.entity.ai.attributes.Attributes;
import net.minecraft.world.entity.ai.attributes.AttributeInstance;
import net.minecraft.world.entity.ai.attributes.AttributeModifier;
import net.minecraft.world.InteractionHand;
import net.minecraft.world.entity.LivingEntity;
import net.minecraft.world.InteractionResult;
import net.minecraft.world.entity.player.Player;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.Level;



public class Puca_amulet extends Item {
    public Puca_amulet(Properties properties) {
        super(properties);
    }


    public InteractionResult use(Level level, Player user, InteractionHand hand, LivingEntity entity) {
        if (level.isClientSide()){
            return InteractionResult.PASS;
        }
        AttributeInstance SCALE = entity.getAttribute(Attributes.SCALE);
        SCALE.addTransientModifier(
                new AttributeModifier(
                        Pucamodfest.id("Reduced_scale"), // the ID of your modifier, should be static so it can be removed
                        0.25, // how much to modify it
                        AttributeModifier.Operation.ADD_VALUE // what operator to use, see the wiki page linked above
                )
        );
        return null;
    }
}
