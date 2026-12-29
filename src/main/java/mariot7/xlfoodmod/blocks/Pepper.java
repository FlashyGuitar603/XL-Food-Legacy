package mariot7.xlfoodmod.blocks;

import net.minecraft.item.Item;

import static mariot7.xlfoodmod.init.ItemListxlfoodmod.*;

public class Pepper extends Crops {

	public Pepper(String name) {
        super(name);
	}

	@Override
	public Item getSeed() {
		return pepper_seeds;
	}

	@Override
	public Item getCrop() {
		return pepper;
	}
}