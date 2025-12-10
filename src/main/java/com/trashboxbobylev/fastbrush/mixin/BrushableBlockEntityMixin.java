package com.trashboxbobylev.fastbrush.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.trashboxbobylev.fastbrush.Config;
import net.minecraft.world.level.block.entity.BrushableBlockEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// Changes the brushable block's loot sequence speed to match new brushing speed
@Mixin(BrushableBlockEntity.class)
public class BrushableBlockEntityMixin {
    @Definition(id = "coolDownEndsAtTick", field = "Lnet/minecraft/world/level/block/entity/BrushableBlockEntity;coolDownEndsAtTick:J")
    @Expression("this.coolDownEndsAtTick = ? + @(10)")
    @ModifyExpressionValue(method = "brush", at = @At("MIXINEXTRAS:EXPRESSION"))
    private long fastbrush_brushingtiming(long original){
        return Config.tickAmount;
    }
}
