package com.moigferdsrte.vkbc;

import com.moigferdsrte.vkbc.init.ModItems;
import com.mojang.logging.LogUtils;
import net.minecraftforge.eventbus.api.IEventBus;
import net.minecraftforge.fml.ModContainer;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.javafmlmod.FMLJavaModLoadingContext;
import org.slf4j.Logger;

@Mod(VineryKaleidoscopeTavernbottlecompat.MODID)
public class VineryKaleidoscopeTavernbottlecompat {

    public static final String MODID = "vkbc";

    public static final Logger LOGGER = LogUtils.getLogger();


    public VineryKaleidoscopeTavernbottlecompat(FMLJavaModLoadingContext ctx) {
        IEventBus modEventBus = ctx.getModEventBus();
        ModItems.ITEMS.register(modEventBus);
    }


}
