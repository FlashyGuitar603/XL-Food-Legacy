package mariot7.xlfoodmod.plugin;

import cofh.core.util.helpers.ItemHelper;
import cofh.thermalexpansion.util.managers.machine.InsolatorManager;
import cofh.thermalexpansion.util.managers.machine.SawmillManager;
import cofh.thermalexpansion.util.managers.machine.TransposerManager;
import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

import static cofh.thermalfoundation.item.ItemMaterial.dustBiomass;
import static mariot7.xlfoodmod.init.BlockListxlfoodmod.*;
import static net.minecraftforge.fluids.FluidRegistry.*;
import static mariot7.xlfoodmod.init.ItemListxlfoodmod.*;

public class Thermal {

    public static void preInit() {}

    public static void init() {

        ItemStack XLGrass = new ItemStack(Item.getItemFromBlock(grass));
        ItemStack VanillaFlower = new ItemStack(Item.getItemFromBlock(vanilla_flower));
        ItemStack OrangeSapling = new ItemStack(Item.getItemFromBlock(orange_sapling));

        // Phytogenic Insolator

        InsolatorManager.addDefaultRecipe(XLGrass, ItemHelper.cloneStack(XLGrass, 2), ItemStack.EMPTY, 0);
        InsolatorManager.addDefaultRecipe(VanillaFlower, ItemHelper.cloneStack(VanillaFlower, 2), ItemStack.EMPTY, 0);

        // Phytogenic Insolator tree augment

        InsolatorManager.addDefaultTreeRecipe(4800, OrangeSapling, new ItemStack(orange, 4), OrangeSapling, 100);

        // Fluid Transposer

        TransposerManager.addFillRecipe(4000, new ItemStack(cup_glass), new ItemStack(cup_water), new FluidStack(WATER, 250), true);

        // Sawmill

        SawmillManager.addRecipe(2000, new ItemStack(pepper, 8, 0), dustBiomass, new ItemStack(pepper_seeds), 50);
        SawmillManager.addRecipe(2000, new ItemStack(corn, 8, 0), dustBiomass, new ItemStack(corn_seeds), 50);
        SawmillManager.addRecipe(2000, new ItemStack(cucumber, 8, 0), dustBiomass, new ItemStack(cucumber_seeds), 50);
        SawmillManager.addRecipe(2000, new ItemStack(lettuce, 8, 0), dustBiomass, new ItemStack(lettuce_seeds), 50);
        SawmillManager.addRecipe(2000, new ItemStack(tomato, 8, 0), dustBiomass, new ItemStack(tomato_seeds), 50);
        SawmillManager.addRecipe(2000, new ItemStack(strawberry, 8, 0), dustBiomass, new ItemStack(strawberry_seeds), 50);

        SawmillManager.addRecipe(2000, new ItemStack(onion, 8, 0), dustBiomass);
        SawmillManager.addRecipe(2000, new ItemStack(orange, 8, 0), dustBiomass);
    }

    public static void postInit() {}
}