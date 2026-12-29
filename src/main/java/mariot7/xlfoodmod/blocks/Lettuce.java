package mariot7.xlfoodmod.blocks;

import net.minecraft.item.Item;

import static mariot7.xlfoodmod.init.ItemListxlfoodmod.*;

public class Lettuce extends Crops {

	public Lettuce(String name) {
        super(name);
	}

	@Override
	public Item getSeed() {
		return lettuce_seeds;
	}

	@Override
	public Item getCrop() {
		return lettuce;
	}
}