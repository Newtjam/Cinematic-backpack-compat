package dev.dyslexic.cinematic.client;

import com.tiviacz.travelersbackpack.common.recipes.ShapedBackpackRecipe;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.crafting.CraftingBookCategory;
import net.minecraft.world.item.crafting.CraftingRecipe;
import net.minecraft.world.item.crafting.Recipe;
import net.minecraft.world.item.crafting.RecipeHolder;
import net.minecraft.world.item.crafting.ShapedRecipe;

/** Client-side recipe-guide adapter; does not change server crafting logic. */
public final class BackpackGuideEntries {
    private BackpackGuideEntries() {}

    @SuppressWarnings("unchecked")
    public static void append(List<?> rawEntries) {
        List<TableRecipeGuide.Entry> entries = (List<TableRecipeGuide.Entry>) rawEntries;
        Set<Object> knownIds = new HashSet<>();
        for (TableRecipeGuide.Entry entry : entries) {
            if (entry.holder != null) {
                knownIds.add(entry.holder.id());
            }
        }

        for (RecipeHolder<CraftingRecipe> holder : ClientRecipes.crafting()) {
            if (!(holder.value() instanceof ShapedBackpackRecipe backpack)
                    || knownIds.contains(holder.id())
                    || backpack.getWidth() > 3 || backpack.getHeight() > 3) {
                continue;
            }

            ItemStack preview = backpack.result.create();
            if (preview.isEmpty()) {
                continue;
            }

            // The guide needs a shaped preview; crafting uses the original recipe.
            ShapedRecipe viewRecipe = new ShapedRecipe(
                    new Recipe.CommonInfo(true),
                    new CraftingRecipe.CraftingBookInfo(CraftingBookCategory.MISC, ""),
                    backpack.pattern,
                    backpack.result
            );
            entries.add(new TableRecipeGuide.Entry(
                    new RecipeHolder<>(holder.id(), viewRecipe), preview));
            knownIds.add(holder.id());
        }
    }
}
