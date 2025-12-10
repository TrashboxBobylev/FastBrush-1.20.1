package com.trashboxbobylev.fastbrush.mixin;

import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.trashboxbobylev.fastbrush.Config;
import net.minecraft.world.item.BrushItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// Changes the brush dust and sound speed to match new brushing speed
@Mixin(BrushItem.class)
public class BrushItemMixin {
    @Expression("? % @(10) == ?")
    @ModifyExpressionValue(method = "onUseTick", at = @At("MIXINEXTRAS:EXPRESSION"))
    private int fastbrush_brushAnimTiming_arg1(int original){
        return Config.tickAmount;
    }

    @Expression("? % ? == @(5)")
    @ModifyExpressionValue(method = "onUseTick", at = @At("MIXINEXTRAS:EXPRESSION"))
    private int fastbrush_brushAnimTiming_arg2(int original){
        return Config.tickAmount / 2;
    }
}
