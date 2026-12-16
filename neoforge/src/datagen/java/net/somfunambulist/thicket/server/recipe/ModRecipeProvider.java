package net.somfunambulist.thicket.server.recipe;

import net.mehvahdjukaar.moonlight.api.resources.assets.LangBuilder;
import net.minecraft.core.HolderLookup;
import net.minecraft.data.PackOutput;
import net.minecraft.data.recipes.RecipeCategory;
import net.minecraft.data.recipes.RecipeOutput;
import net.minecraft.data.recipes.RecipeProvider;
import net.minecraft.data.recipes.SingleItemRecipeBuilder;
import net.minecraft.world.item.Items;
import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.level.ItemLike;
import net.minecraft.world.level.block.Block;
import net.somfunambulist.thicket.content.blocks.BanisterBlock;
import net.somfunambulist.thicket.content.blocks.CarvingBlock;
import net.somfunambulist.thicket.content.recipes.PocketKnifeOnItemRecipe;
import net.somfunambulist.thicket.registry.blockset.ModBlockSets;
import net.somfunambulist.thicket.registry.ModItems;
import net.somfunambulist.thicket.registry.blockset.ThicketDynamicBlockTypes;

import java.util.concurrent.CompletableFuture;

import static net.somfunambulist.thicket.ThicketHelper.path;

public class ModRecipeProvider extends RecipeProvider {

    public ModRecipeProvider(PackOutput output, CompletableFuture<HolderLookup.Provider> registries) {
        super(output, registries);
    }

    protected void buildRecipes(RecipeOutput recipeOutput) {
        pocketKnifeItem(Items.ACACIA_SAPLING, Items.BONE_MEAL, 1, recipeOutput);

        ModBlockSets.DYNAMIC_BLOCKS.forEach((wood, blocks) -> {
            if (!wood.isVanilla()) return;
            var optionalCarving = ModBlockSets.getBlockForType(ThicketDynamicBlockTypes.CARVING, blocks);
            optionalCarving.ifPresent(block -> {
                var strippedBlock = wood.getBlockOfThis("stripped_log");
                if (strippedBlock != null) {
                    pocketKnifeBlock(strippedBlock, block, recipeOutput);
                }
            });


        });
    }

    public void pocketKnifeItem(ItemLike ingredient, ItemLike result, int count, RecipeOutput recipeOutput) {
        var builder = new SingleItemRecipeBuilder(RecipeCategory.MISC, PocketKnifeOnItemRecipe::new, Ingredient.of(ingredient), result, count);
        builder.unlockedBy(getHasName(ingredient), has(ingredient));
        builder.save(recipeOutput, path("pocket_knife/" + getItemName(result)));
    }

    public void pocketKnifeBlock(Block input, Block result, RecipeOutput recipeOutput) {
        var builder = new PocketKnifeOnBlockRecipeBuilder(RecipeCategory.MISC, input, result);
        builder.unlockedBy(getHasName(ModItems.POCKET_KNIFE.get()), has(ModItems.POCKET_KNIFE.get()));
        builder.save(recipeOutput);
    }
}
