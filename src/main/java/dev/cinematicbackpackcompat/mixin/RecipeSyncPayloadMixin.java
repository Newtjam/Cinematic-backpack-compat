package dev.cinematicbackpackcompat.mixin;

import net.minecraft.core.registries.BuiltInRegistries;
import net.minecraft.resources.Identifier;
import net.minecraft.world.item.crafting.Recipe;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

/** Includes Traveler's Backpack serializers in the cinematic recipe sync. */
@Mixin(targets = "dev.dyslexic.cinematic.net.RecipeSyncPayload", remap = false)
public abstract class RecipeSyncPayloadMixin {
    @Inject(
            method = "vanillaSerializer(Lnet/minecraft/world/item/crafting/Recipe;)Z",
            at = @At("HEAD"),
            cancellable = true,
            remap = false
    )
    private static void cinematicBackpackCompat$allowTravelerRecipes(
            Recipe<?> recipe,
            CallbackInfoReturnable<Boolean> cir
    ) {
        Identifier serializerId = BuiltInRegistries.RECIPE_SERIALIZER.getKey(recipe.getSerializer());
        if (serializerId != null && "travelersbackpack".equals(serializerId.getNamespace())) {
            cir.setReturnValue(true);
        }
    }
}
