package mariot7.xlfoodmod.blocks;

import net.minecraft.item.Item;

import static mariot7.xlfoodmod.init.ItemListxlfoodmod.*;

public class Corn extends Crops {

	public Corn(String name) {
        super(name);
	}

	@Override
	public Item getSeed() {
		return corn_seeds;
	}

	@Override
	public Item getCrop() {
		return corn;
	}
}