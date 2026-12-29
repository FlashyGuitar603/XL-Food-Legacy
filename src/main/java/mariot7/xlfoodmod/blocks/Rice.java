package mariot7.xlfoodmod.blocks;

import net.minecraft.item.Item;

import static mariot7.xlfoodmod.init.ItemListxlfoodmod.*;

public class Rice extends Crops {

	public Rice(String name) {
        super(name);
	}

	@Override
	public Item getSeed() {
		return rice;
	}

	@Override
	public Item getCrop() {
		return rice;
	}
}