package com.trashboxbobylev.fastbrush.mixin;

import com.llamalad7.mixinextras.expression.Definition;
import com.llamalad7.mixinextras.expression.Expression;
import com.llamalad7.mixinextras.injector.ModifyExpressionValue;
import com.llamalad7.mixinextras.sugar.Local;
import com.trashboxbobylev.fastbrush.Config;
import net.minecraft.client.renderer.ItemInHandRenderer;
import net.minecraft.world.entity.player.Player;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

// Changes the brush swinging animation to match new brushing speed
@Mixin(ItemInHandRenderer.class)
public class ItemInHandRendererMixin {
    @Expression("? % @(10)")
    @ModifyExpressionValue(method = "applyBrushTransform", at = @At("MIXINEXTRAS:EXPRESSION"))
    private int fastbrush_quickerAnimation(int original){
        return Config.tickAmount;
    }
}
