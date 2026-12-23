package mariot7.xlfoodmod.plugin;

import forestry.api.core.ForestryAPI;
import forestry.api.recipes.RecipeManagers;
import forestry.core.fluids.Fluids;
import forestry.core.items.ItemRegistryCore;
import forestry.farming.FarmRegistry;
import forestry.farming.logic.ForestryFarmIdentifier;
import forestry.farming.logic.farmables.FarmableAgingCrop;
import forestry.modules.ForestryModuleUids;
import forestry.modules.ModuleHelper;
import net.minecraft.block.properties.IProperty;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.Fluid;
import net.minecraftforge.fluids.FluidStack;

import static forestry.core.ModuleCore.getItems;
import static mariot7.xlfoodmod.init.BlockListxlfoodmod.*;
import static mariot7.xlfoodmod.init.ItemListxlfoodmod.*;

public class Forestry {

    public static void preInit() {}

    public static void init() {

        ItemRegistryCore coreItems = getItems();

        int seedOilMultiplier = ForestryAPI.activeMode.getIntegerSetting("squeezer.liquid.seed");
        int appleJuiceAmount = ForestryAPI.activeMode.getIntegerSetting("squeezer.liquid.apple");

        Fluid seedOil = Fluids.SEED_OIL.getFluid();
        Fluid juice = Fluids.JUICE.getFluid();

        // Squeezer recipes

        if (seedOil != null) {
            RecipeManagers.squeezerManager.addRecipe(20, new ItemStack(rice, 1, 0), new FluidStack(seedOil, seedOilMultiplier));
            RecipeManagers.squeezerManager.addRecipe(20, new ItemStack(pepper_seeds, 1, 0), new FluidStack(seedOil, seedOilMultiplier));
            RecipeManagers.squeezerManager.addRecipe(20, new ItemStack(corn_seeds, 1, 0), new FluidStack(seedOil, seedOilMultiplier));
            RecipeManagers.squeezerManager.addRecipe(20, new ItemStack(cucumber_seeds, 1, 0), new FluidStack(seedOil, seedOilMultiplier));
            RecipeManagers.squeezerManager.addRecipe(20, new ItemStack(lettuce_seeds, 1, 0), new FluidStack(seedOil, seedOilMultiplier));
            RecipeManagers.squeezerManager.addRecipe(20, new ItemStack(tomato_seeds, 1, 0), new FluidStack(seedOil, seedOilMultiplier));
            RecipeManagers.squeezerManager.addRecipe(20, new ItemStack(tomato_seeds, 1, 0), new FluidStack(seedOil, seedOilMultiplier));
        }

        // Add recipes to turn tropicraft's fruits (and pineapple) into fruit juice in a squeezer
        if (juice != null) {
            RecipeManagers.squeezerManager.addRecipe(10, new ItemStack(orange), new FluidStack(juice, 2 * appleJuiceAmount), coreItems.mulch.getItemStack(), 10);
            RecipeManagers.squeezerManager.addRecipe(10, new ItemStack(strawberry), new FluidStack(juice, 2 * appleJuiceAmount), coreItems.mulch.getItemStack(), 10);
            RecipeManagers.squeezerManager.addRecipe(10, new ItemStack(onion), new FluidStack(juice, 2 * appleJuiceAmount), coreItems.mulch.getItemStack(), 10);
        }

        // Crates

        /*
        if (moduleManager.isModuleEnabled(Constants.MOD_ID, ForestryModuleUids.CRATE)) {

            ICrateRegistry crateRegistry = StorageManager.crateRegistry;

            crateRegistry.registerCrate(pepper);
            crateRegistry.registerCrate(corn);
            crateRegistry.registerCrate(cucumber);
            crateRegistry.registerCrate(lettuce);
            crateRegistry.registerCrate(onion);
            crateRegistry.registerCrate(tomato);
            crateRegistry.registerCrate(strawberry);
            crateRegistry.registerCrate(orange);
        }
        */

        // Crop Farm

        // Read if forestry's Factory module is enabled run the code below
        if (ModuleHelper.isEnabled(ForestryModuleUids.FACTORY)) {
            if (ModuleHelper.isEnabled(ForestryModuleUids.FARMING) && ForestryFarmIdentifier.CROPS != null) {
                FarmRegistry.getInstance().registerFarmables(ForestryFarmIdentifier.CROPS, new FarmableAgingCrop(new ItemStack(rice), rice_plant, (IProperty<Integer>) rice_plant.getBlockState().getProperty("age"), 7));
                FarmRegistry.getInstance().registerFarmables(ForestryFarmIdentifier.CROPS, new FarmableAgingCrop(new ItemStack(pepper_seeds, 1, 0), pepper_plant, (IProperty<Integer>) pepper_plant.getBlockState().getProperty("age"), 7));
                FarmRegistry.getInstance().registerFarmables(ForestryFarmIdentifier.CROPS, new FarmableAgingCrop(new ItemStack(corn_seeds, 1, 0), corn_plant, (IProperty<Integer>) corn_plant.getBlockState().getProperty("age"), 7));
                FarmRegistry.getInstance().registerFarmables(ForestryFarmIdentifier.CROPS, new FarmableAgingCrop(new ItemStack(cucumber_seeds, 1, 0), cucumber_plant, (IProperty<Integer>) cucumber_plant.getBlockState().getProperty("age"), 7));
                FarmRegistry.getInstance().registerFarmables(ForestryFarmIdentifier.CROPS, new FarmableAgingCrop(new ItemStack(lettuce_seeds, 1, 0), lettuce_plant, (IProperty<Integer>) lettuce_plant.getBlockState().getProperty("age"), 7));
                FarmRegistry.getInstance().registerFarmables(ForestryFarmIdentifier.CROPS, new FarmableAgingCrop(new ItemStack(tomato_seeds, 1, 0), tomato_plant, (IProperty<Integer>) tomato_plant.getBlockState().getProperty("age"), 7));
                FarmRegistry.getInstance().registerFarmables(ForestryFarmIdentifier.CROPS, new FarmableAgingCrop(new ItemStack(strawberry_seeds), strawberry_plant, (IProperty<Integer>) strawberry_plant.getBlockState().getProperty("age"), 7));
                FarmRegistry.getInstance().registerFarmables(ForestryFarmIdentifier.CROPS, new FarmableAgingCrop(new ItemStack(onion), onion_plant, (IProperty<Integer>) onion_plant.getBlockState().getProperty("age"), 7));

                FarmRegistry.getInstance().registerFarmables(ForestryFarmIdentifier.CROPS, new FarmableAgingCrop(new ItemStack(orange_sapling, 1, 0), orange_sapling, (IProperty<Integer>) orange_sapling.getBlockState().getProperty("age"), 3));
            }
        }
    }

    public static void postInit() {}
}