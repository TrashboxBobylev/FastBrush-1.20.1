package com.trashboxbobylev.fastbrush;

import net.minecraftforge.common.ForgeConfigSpec;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.event.config.ModConfigEvent;

// An example config class. This is not required, but it's a good idea to have one to keep your config organized.
// Demonstrates how to use Forge's config APIs
@Mod.EventBusSubscriber(modid = FashBrush.MODID, bus = Mod.EventBusSubscriber.Bus.MOD)
public class Config
{
    private static final ForgeConfigSpec.Builder BUILDER = new ForgeConfigSpec.Builder();
    public static final ForgeConfigSpec.IntValue TICK_AMOUNT = BUILDER
            .comment("The tick rate for brush progress.")
            .defineInRange("tickAmount", 4, 2, 10);

    static final ForgeConfigSpec SPEC = BUILDER.build();

    public static int tickAmount;

    @SubscribeEvent
    static void onLoad(final ModConfigEvent event)
    {
        tickAmount = TICK_AMOUNT.get();
    }
}
