package mariot7.xlfoodmod.init;

import net.minecraft.init.Items;
import net.minecraft.item.ItemStack;
import net.minecraftforge.fml.common.registry.GameRegistry;
import net.minecraftforge.oredict.OreDictionary;

import static mariot7.xlfoodmod.init.ItemListxlfoodmod.*;
import static net.minecraft.init.Blocks.*;

public class Smeltingxlfoodmod {

	public static void initSmelting() {

		GameRegistry.addSmelting(rice, new ItemStack(fried_rice), 0.35F);
		GameRegistry.addSmelting(cheese, new ItemStack(cheese_puff), 0.35F);
		GameRegistry.addSmelting(Items.EGG, new ItemStack(fried_egg), 0.35F);
		GameRegistry.addSmelting(Items.ROTTEN_FLESH, new ItemStack(flesh), 0.35F);
		GameRegistry.addSmelting(raw_chicken_wing, new ItemStack(cooked_chicken_wing), 0.35F);
		GameRegistry.addSmelting(onion, new ItemStack(onion_rings, 4), 0.35F);
		GameRegistry.addSmelting(Items.SUGAR, new ItemStack(marshmallow), 0.35F);
		GameRegistry.addSmelting(marshmallow, new ItemStack(roasted_marshmallow), 0.35F);
		GameRegistry.addSmelting(tomato, new ItemStack(tomato_sauce), 0.35F);
		GameRegistry.addSmelting(pepper, new ItemStack(hot_sauce), 0.35F);
		GameRegistry.addSmelting(new ItemStack(Items.DYE, 1, 3), new ItemStack(chocolate_syrup), 0.35F);
		GameRegistry.addSmelting(calamari_raw, new ItemStack(calamari_cooked), 0.35F);
		GameRegistry.addSmelting(corn, new ItemStack(popcorn, 4), 0.35F);

		// Shoutout to sabre_penguin in the coalition discord for the help on this one.
		if (OreDictionary.doesOreNameExist("cropSeaweed")){
			for (ItemStack input: OreDictionary.getOres("cropSeaweed"))
			{
				GameRegistry.addSmelting(input, new ItemStack(seaweed), 0.35F);
			}
		} else {
			GameRegistry.addSmelting(new ItemStack(TALLGRASS, 1, 1), new ItemStack(seaweed), 0.35F);
		}
    }
}