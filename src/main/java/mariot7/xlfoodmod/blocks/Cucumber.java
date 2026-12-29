package mariot7.xlfoodmod.blocks;

import net.minecraft.item.Item;

import static mariot7.xlfoodmod.init.ItemListxlfoodmod.*;

public class Cucumber extends Crops {

	public Cucumber(String name) {
        super(name);
	}

	@Override
	public Item getSeed() {
		return cucumber_seeds;
	}

	@Override
	public Item getCrop() {
		return cucumber;
	}
}