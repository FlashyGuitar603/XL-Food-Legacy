package mariot7.xlfoodmod.plugin;

import cofh.core.util.helpers.ItemHelper;
import cofh.thermalexpansion.util.managers.machine.InsolatorManager;
import cofh.thermalexpansion.util.managers.machine.TransposerManager;

import net.minecraft.item.Item;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fluids.FluidStack;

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

        TransposerManager.addFillRecipe(4000, new ItemStack(cup_glass), new ItemStack(cup_water), new FluidStack(WATER, 1000), true);
        //TransposerManager.addExtractRecipe(400, new ItemStack(tropicsWaterBucket), new ItemStack(BUCKET), new FluidStack(TCFluidRegistry.tropicsWater, 1000), 100, false);
    }

    public static void postInit() {}
}