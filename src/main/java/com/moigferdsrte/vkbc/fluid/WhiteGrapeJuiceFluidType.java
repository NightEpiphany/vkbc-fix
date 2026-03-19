package com.moigferdsrte.vkbc.fluid;

import com.github.ysbbbbbb.kaleidoscopetavern.fluid.JuiceFluidType;
import net.minecraft.resources.ResourceLocation;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.minecraftforge.client.extensions.common.IClientFluidTypeExtensions;

import java.util.function.Consumer;

import static com.moigferdsrte.vkbc.VineryKaleidoscopeTavernbottlecompat.MODID;

public class WhiteGrapeJuiceFluidType extends JuiceFluidType {

    public WhiteGrapeJuiceFluidType(ResourceLocation id, int lightLevel) {
        super(id, lightLevel);
    }

    @OnlyIn(Dist.CLIENT)
    @Override
    public void initializeClient(Consumer<IClientFluidTypeExtensions> consumer) {
        consumer.accept(new IClientFluidTypeExtensions() {
            public ResourceLocation getStillTexture() {
                return ResourceLocation.fromNamespaceAndPath(MODID, "block/white_grape_juice_still");
            }

            public ResourceLocation getFlowingTexture() {
                return ResourceLocation.fromNamespaceAndPath(MODID, "block/white_grape_juice_flow");
            }
        });
    }
}
