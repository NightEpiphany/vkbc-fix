package com.moigferdsrte.vkbc.init;

import com.github.ysbbbbbb.kaleidoscopetavern.KaleidoscopeTavern;
import com.github.ysbbbbbb.kaleidoscopetavern.fluid.JuiceFluidType;
import com.moigferdsrte.vkbc.fluid.AppleJuiceFluidType;
import com.moigferdsrte.vkbc.fluid.WhiteGrapeJuiceFluidType;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.world.level.material.Fluid;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.fluids.FluidType;
import net.minecraftforge.fluids.ForgeFlowingFluid;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegisterEvent;
import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.fluids.ForgeFlowingFluid.Properties;

import static com.moigferdsrte.vkbc.VineryKaleidoscopeTavernbottlecompat.MODID;
import static net.minecraftforge.registries.ForgeRegistries.FLUIDS;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class ModFluids {
    public static final ResourceLocation RED_GRAPE_JUICE_ID = ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "grape_juice");
    public static final ResourceLocation FLOWING_RED_GRAPE_JUICE_ID = ResourceLocation.fromNamespaceAndPath(KaleidoscopeTavern.MOD_ID, "flowing_grape_juice");

    public static final ResourceLocation WHITE_GRAPE_JUICE_ID = ResourceLocation.fromNamespaceAndPath(MODID, "white_grape_juice");
    public static final ResourceLocation FLOWING_WHITE_GRAPE_JUICE_ID = ResourceLocation.fromNamespaceAndPath(MODID, "flowing_white_grape_juice");

    public static final ResourceLocation SAVANNA_WHITE_GRAPE_JUICE_ID = ResourceLocation.fromNamespaceAndPath(MODID, "savanna_white_grape_juice");
    public static final ResourceLocation FLOWING_SAVANNA_WHITE_GRAPE_JUICE_ID = ResourceLocation.fromNamespaceAndPath(MODID, "flowing_savanna_white_grape_juice");

    public static final ResourceLocation SAVANNA_RED_GRAPE_JUICE_ID = ResourceLocation.fromNamespaceAndPath(MODID, "savanna_red_grape_juice");
    public static final ResourceLocation FLOWING_SAVANNA_RED_GRAPE_JUICE_ID = ResourceLocation.fromNamespaceAndPath(MODID, "flowing_savanna_red_grape_juice");

    public static final ResourceLocation TAIGA_WHITE_GRAPE_JUICE_ID = ResourceLocation.fromNamespaceAndPath(MODID, "taiga_white_grape_juice");
    public static final ResourceLocation FLOWING_TAIGA_WHITE_GRAPE_JUICE_ID = ResourceLocation.fromNamespaceAndPath(MODID, "flowing_taiga_white_grape_juice");

    public static final ResourceLocation TAIGA_RED_GRAPE_JUICE_ID = ResourceLocation.fromNamespaceAndPath(MODID, "taiga_red_grape_juice");
    public static final ResourceLocation FLOWING_TAIGA_RED_GRAPE_JUICE_ID = ResourceLocation.fromNamespaceAndPath(MODID, "flowing_taiga_red_grape_juice");

    public static final ResourceLocation JUNGLE_WHITE_GRAPE_JUICE_ID = ResourceLocation.fromNamespaceAndPath(MODID, "jungle_white_grape_juice");
    public static final ResourceLocation FLOWING_JUNGLE_WHITE_GRAPE_JUICE_ID = ResourceLocation.fromNamespaceAndPath(MODID, "flowing_jungle_white_grape_juice");

    public static final ResourceLocation JUNGLE_RED_GRAPE_JUICE_ID = ResourceLocation.fromNamespaceAndPath(MODID, "jungle_red_grape_juice");
    public static final ResourceLocation FLOWING_JUNGLE_RED_GRAPE_JUICE_ID = ResourceLocation.fromNamespaceAndPath(MODID, "flowing_jungle_red_grape_juice");

    public static final ResourceLocation APPLE_JUICE_ID = ResourceLocation.fromNamespaceAndPath(MODID, "apple_juice");
    public static final ResourceLocation FLOWING_APPLE_JUICE_ID = ResourceLocation.fromNamespaceAndPath(MODID, "flowing_apple_juice");

    public static final RegistryObject<FluidType> WHITE_GRAPE_JUICE_TYPE = RegistryObject.create(WHITE_GRAPE_JUICE_ID, ForgeRegistries.Keys.FLUID_TYPES.location(), MODID);
    public static final RegistryObject<FluidType> SAVANNA_RED_GRAPE_JUICE_TYPE = RegistryObject.create(SAVANNA_RED_GRAPE_JUICE_ID, ForgeRegistries.Keys.FLUID_TYPES.location(), MODID);
    public static final RegistryObject<FluidType> SAVANNA_WHITE_GRAPE_JUICE_TYPE = RegistryObject.create(SAVANNA_WHITE_GRAPE_JUICE_ID, ForgeRegistries.Keys.FLUID_TYPES.location(), MODID);
    public static final RegistryObject<FluidType> TAIGA_RED_GRAPE_JUICE_TYPE = RegistryObject.create(TAIGA_RED_GRAPE_JUICE_ID, ForgeRegistries.Keys.FLUID_TYPES.location(), MODID);
    public static final RegistryObject<FluidType> TAIGA_WHITE_GRAPE_JUICE_TYPE = RegistryObject.create(TAIGA_WHITE_GRAPE_JUICE_ID, ForgeRegistries.Keys.FLUID_TYPES.location(), MODID);
    public static final RegistryObject<FluidType> JUNGLE_RED_GRAPE_JUICE_TYPE = RegistryObject.create(JUNGLE_RED_GRAPE_JUICE_ID, ForgeRegistries.Keys.FLUID_TYPES.location(), MODID);
    public static final RegistryObject<FluidType> JUNGLE_WHITE_GRAPE_JUICE_TYPE = RegistryObject.create(JUNGLE_WHITE_GRAPE_JUICE_ID, ForgeRegistries.Keys.FLUID_TYPES.location(), MODID);
    public static final RegistryObject<FluidType> APPLE_JUICE_TYPE = RegistryObject.create(APPLE_JUICE_ID, ForgeRegistries.Keys.FLUID_TYPES.location(), MODID);

    public static final RegistryObject<Fluid> WHITE_GRAPE_JUICE = RegistryObject.create(WHITE_GRAPE_JUICE_ID, FLUIDS);
    public static final RegistryObject<Fluid> FLOWING_WHITE_GRAPE_JUICE = RegistryObject.create(FLOWING_WHITE_GRAPE_JUICE_ID, FLUIDS);
    public static final RegistryObject<Fluid> RED_GRAPE_JUICE = RegistryObject.create(RED_GRAPE_JUICE_ID, FLUIDS);
    public static final RegistryObject<Fluid> FLOWING_RED_GRAPE_JUICE = RegistryObject.create(FLOWING_RED_GRAPE_JUICE_ID, FLUIDS);
    public static final RegistryObject<Fluid> SAVANNA_WHITE_GRAPE_JUICE = RegistryObject.create(SAVANNA_WHITE_GRAPE_JUICE_ID, FLUIDS);
    public static final RegistryObject<Fluid> FLOWING_SAVANNA_WHITE_GRAPE_JUICE = RegistryObject.create(FLOWING_SAVANNA_WHITE_GRAPE_JUICE_ID, FLUIDS);
    public static final RegistryObject<Fluid> SAVANNA_RED_GRAPE_JUICE = RegistryObject.create(SAVANNA_RED_GRAPE_JUICE_ID, FLUIDS);
    public static final RegistryObject<Fluid> FLOWING_SAVANNA_RED_GRAPE_JUICE = RegistryObject.create(FLOWING_SAVANNA_RED_GRAPE_JUICE_ID, FLUIDS);
    public static final RegistryObject<Fluid> TAIGA_WHITE_GRAPE_JUICE = RegistryObject.create(TAIGA_WHITE_GRAPE_JUICE_ID, FLUIDS);
    public static final RegistryObject<Fluid> FLOWING_TAIGA_WHITE_GRAPE_JUICE = RegistryObject.create(FLOWING_TAIGA_WHITE_GRAPE_JUICE_ID, FLUIDS);
    public static final RegistryObject<Fluid> TAIGA_RED_GRAPE_JUICE = RegistryObject.create(TAIGA_RED_GRAPE_JUICE_ID, FLUIDS);
    public static final RegistryObject<Fluid> FLOWING_TAIGA_RED_GRAPE_JUICE = RegistryObject.create(FLOWING_TAIGA_RED_GRAPE_JUICE_ID, FLUIDS);
    public static final RegistryObject<Fluid> JUNGLE_WHITE_GRAPE_JUICE = RegistryObject.create(JUNGLE_WHITE_GRAPE_JUICE_ID, FLUIDS);
    public static final RegistryObject<Fluid> FLOWING_JUNGLE_WHITE_GRAPE_JUICE = RegistryObject.create(FLOWING_JUNGLE_WHITE_GRAPE_JUICE_ID, FLUIDS);
    public static final RegistryObject<Fluid> JUNGLE_RED_GRAPE_JUICE = RegistryObject.create(JUNGLE_RED_GRAPE_JUICE_ID, FLUIDS);
    public static final RegistryObject<Fluid> FLOWING_JUNGLE_RED_GRAPE_JUICE = RegistryObject.create(FLOWING_JUNGLE_RED_GRAPE_JUICE_ID, FLUIDS);
    public static final RegistryObject<Fluid> APPLE_JUICE = RegistryObject.create(APPLE_JUICE_ID, FLUIDS);
    public static final RegistryObject<Fluid> FLOWING_APPLE_JUICE = RegistryObject.create(FLOWING_APPLE_JUICE_ID, FLUIDS);

    @SubscribeEvent
    public static void register(RegisterEvent event) {
        event.register(ForgeRegistries.Keys.FLUID_TYPES, helper -> {
            helper.register(RED_GRAPE_JUICE_ID, new JuiceFluidType(RED_GRAPE_JUICE_ID, 0));
            helper.register(WHITE_GRAPE_JUICE_ID, new WhiteGrapeJuiceFluidType(WHITE_GRAPE_JUICE_ID, 0));
            helper.register(SAVANNA_RED_GRAPE_JUICE_ID, new JuiceFluidType(SAVANNA_RED_GRAPE_JUICE_ID, 0));
            helper.register(SAVANNA_WHITE_GRAPE_JUICE_ID, new WhiteGrapeJuiceFluidType(SAVANNA_WHITE_GRAPE_JUICE_ID, 0));
            helper.register(TAIGA_RED_GRAPE_JUICE_ID, new JuiceFluidType(TAIGA_RED_GRAPE_JUICE_ID, 0));
            helper.register(TAIGA_WHITE_GRAPE_JUICE_ID, new WhiteGrapeJuiceFluidType(TAIGA_WHITE_GRAPE_JUICE_ID, 0));
            helper.register(JUNGLE_RED_GRAPE_JUICE_ID, new JuiceFluidType(JUNGLE_RED_GRAPE_JUICE_ID, 0));
            helper.register(JUNGLE_WHITE_GRAPE_JUICE_ID, new WhiteGrapeJuiceFluidType(JUNGLE_WHITE_GRAPE_JUICE_ID, 0));
            helper.register(APPLE_JUICE_ID, new AppleJuiceFluidType(APPLE_JUICE_ID, 0));
        });

        event.register(ForgeRegistries.Keys.FLUIDS, helper -> {
            Properties grapeJuice1 = new Properties(WHITE_GRAPE_JUICE_TYPE, WHITE_GRAPE_JUICE, FLOWING_WHITE_GRAPE_JUICE).bucket(ModItems.WHITE_GRAPE_JUICE_BUCKET);
            helper.register(WHITE_GRAPE_JUICE_ID, new ForgeFlowingFluid.Source(grapeJuice1));
            helper.register(FLOWING_WHITE_GRAPE_JUICE_ID, new ForgeFlowingFluid.Flowing(grapeJuice1));
            Properties grapeJuice2 = new Properties(com.github.ysbbbbbb.kaleidoscopetavern.init.ModFluids.GRAPE_JUICE_TYPE, RED_GRAPE_JUICE, FLOWING_RED_GRAPE_JUICE).bucket(ModItems.RED_GRAPE_JUICE_BUCKET);
            helper.register(RED_GRAPE_JUICE_ID, new ForgeFlowingFluid.Source(grapeJuice2));
            helper.register(FLOWING_RED_GRAPE_JUICE_ID, new ForgeFlowingFluid.Flowing(grapeJuice2));
            Properties grapeJuice3 = new Properties(SAVANNA_RED_GRAPE_JUICE_TYPE, SAVANNA_RED_GRAPE_JUICE, FLOWING_SAVANNA_RED_GRAPE_JUICE).bucket(ModItems.SAVANNA_RED_GRAPE_JUICE_BUCKET);
            helper.register(SAVANNA_RED_GRAPE_JUICE_ID, new ForgeFlowingFluid.Source(grapeJuice3));
            helper.register(FLOWING_SAVANNA_RED_GRAPE_JUICE_ID, new ForgeFlowingFluid.Flowing(grapeJuice3));
            Properties grapeJuice4 = new Properties(SAVANNA_WHITE_GRAPE_JUICE_TYPE, SAVANNA_WHITE_GRAPE_JUICE, FLOWING_SAVANNA_WHITE_GRAPE_JUICE).bucket(ModItems.SAVANNA_WHITE_GRAPE_JUICE_BUCKET);
            helper.register(SAVANNA_WHITE_GRAPE_JUICE_ID, new ForgeFlowingFluid.Source(grapeJuice4));
            helper.register(FLOWING_SAVANNA_WHITE_GRAPE_JUICE_ID, new ForgeFlowingFluid.Flowing(grapeJuice4));
            Properties grapeJuice5 = new Properties(TAIGA_RED_GRAPE_JUICE_TYPE, TAIGA_RED_GRAPE_JUICE, FLOWING_TAIGA_RED_GRAPE_JUICE).bucket(ModItems.TAIGA_RED_GRAPE_JUICE_BUCKET);
            helper.register(TAIGA_RED_GRAPE_JUICE_ID, new ForgeFlowingFluid.Source(grapeJuice5));
            helper.register(FLOWING_TAIGA_RED_GRAPE_JUICE_ID, new ForgeFlowingFluid.Flowing(grapeJuice5));
            Properties grapeJuice6 = new Properties(TAIGA_WHITE_GRAPE_JUICE_TYPE, TAIGA_WHITE_GRAPE_JUICE, FLOWING_TAIGA_WHITE_GRAPE_JUICE).bucket(ModItems.TAIGA_WHITE_GRAPE_JUICE_BUCKET);
            helper.register(TAIGA_WHITE_GRAPE_JUICE_ID, new ForgeFlowingFluid.Source(grapeJuice6));
            helper.register(FLOWING_TAIGA_WHITE_GRAPE_JUICE_ID, new ForgeFlowingFluid.Flowing(grapeJuice6));
            Properties grapeJuice7 = new Properties(JUNGLE_RED_GRAPE_JUICE_TYPE, JUNGLE_RED_GRAPE_JUICE, FLOWING_JUNGLE_RED_GRAPE_JUICE).bucket(ModItems.JUNGLE_RED_GRAPE_JUICE_BUCKET);
            helper.register(JUNGLE_RED_GRAPE_JUICE_ID, new ForgeFlowingFluid.Source(grapeJuice7));
            helper.register(FLOWING_JUNGLE_RED_GRAPE_JUICE_ID, new ForgeFlowingFluid.Flowing(grapeJuice7));
            Properties grapeJuice8 = new Properties(JUNGLE_WHITE_GRAPE_JUICE_TYPE, JUNGLE_WHITE_GRAPE_JUICE, FLOWING_JUNGLE_WHITE_GRAPE_JUICE).bucket(ModItems.JUNGLE_WHITE_GRAPE_JUICE_BUCKET);
            helper.register(JUNGLE_WHITE_GRAPE_JUICE_ID, new ForgeFlowingFluid.Source(grapeJuice8));
            helper.register(FLOWING_JUNGLE_WHITE_GRAPE_JUICE_ID, new ForgeFlowingFluid.Flowing(grapeJuice8));
            Properties grapeJuice9 = new Properties(APPLE_JUICE_TYPE, APPLE_JUICE, FLOWING_APPLE_JUICE).bucket(ModItems.APPLE_JUICE_BUCKET);
            helper.register(APPLE_JUICE_ID, new ForgeFlowingFluid.Source(grapeJuice9));
            helper.register(FLOWING_APPLE_JUICE_ID, new ForgeFlowingFluid.Flowing(grapeJuice9));
        });
    }


}
