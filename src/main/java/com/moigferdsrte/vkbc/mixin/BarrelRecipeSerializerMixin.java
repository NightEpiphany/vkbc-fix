package com.moigferdsrte.vkbc.mixin;

import com.github.ysbbbbbb.kaleidoscopetavern.crafting.serializer.BarrelRecipeSerializer;
import com.github.ysbbbbbb.kaleidoscopetavern.init.ModItems;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.ItemStack;
import net.satisfy.vinery.core.item.DrinkBlockItem;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Redirect;

@Mixin(BarrelRecipeSerializer.class)
public class BarrelRecipeSerializerMixin {

    @Redirect(
            method = "fromJson(Lnet/minecraft/resources/ResourceLocation;Lcom/google/gson/JsonObject;)Lcom/github/ysbbbbbb/kaleidoscopetavern/crafting/recipe/BarrelRecipe;",
            at = @At(
                    value = "INVOKE",
                    target = "Lnet/minecraft/world/item/ItemStack;getItem()Lnet/minecraft/world/item/Item;",
                    ordinal = 0
            ))
    public Item transformation(ItemStack instance) {
        if (instance.getItem() instanceof DrinkBlockItem) {
            // 代理一下，过个安检就行~
            return ModItems.CHAMPAGNE.get();
        }
        return instance.getItem();
    }
}
