package mariot7.xlfoodmod.blocks;

import net.minecraft.item.Item;

import static mariot7.xlfoodmod.init.ItemListxlfoodmod.*;

public class Strawberry extends Crops {

	public Strawberry(String name) {
        super(name);
	}

	@Override
	public Item getSeed() {
		return strawberry_seeds;
	}

	@Override
	public Item getCrop() {
		return strawberry;
	}
}