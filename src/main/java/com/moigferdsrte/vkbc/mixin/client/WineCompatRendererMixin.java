package com.moigferdsrte.vkbc.mixin.client;

import net.minecraft.world.level.block.state.BlockState;
import net.minecraft.world.level.block.state.properties.Property;
import net.minecraftforge.api.distmarker.Dist;
import net.minecraftforge.api.distmarker.OnlyIn;
import net.satisfy.vinery.client.render.block.storage.BigBottleRenderer;
import net.satisfy.vinery.client.render.block.storage.FourBottleRenderer;
import net.satisfy.vinery.client.render.block.storage.NineBottleRenderer;
import net.satisfy.vinery.client.render.block.storage.WineBoxRenderer;
import net.satisfy.vinery.core.block.WineBottleBlock;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin({
                BigBottleRenderer.class,
                FourBottleRenderer.class,
                NineBottleRenderer.class,
                WineBoxRenderer.class
        })
@OnlyIn(Dist.CLIENT)
public class WineCompatRendererMixin {

    @Redirect(
            method = "render",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/level/block/state/BlockState;setValue(Lnet/minecraft/world/level/block/state/properties/Property;Ljava/lang/Comparable;)Ljava/lang/Object;"
            )
    )
    private Object vkbc$redirectSetValue(BlockState state, Property<?> property, Comparable<?> value) {
        // 仅当尝试设置 FAKE_MODEL 且当前状态没有该属性时跳过
        if (property == WineBottleBlock.FAKE_MODEL && !state.hasProperty(property)) {
            return state;  // 属性不存在，返回原状态
        }
        // 否则正常调用 setValue
        return state.setValue(WineBottleBlock.FAKE_MODEL, false);
    }
}
