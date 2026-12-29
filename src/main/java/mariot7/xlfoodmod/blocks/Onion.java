package mariot7.xlfoodmod.blocks;

import net.minecraft.item.Item;

import static mariot7.xlfoodmod.init.ItemListxlfoodmod.*;

public class Onion extends Crops {

	public Onion(String name) {
        super(name);
        this.name = name;
	}

	@Override
	public Item getSeed() {
		return onion;
	}

	@Override
	public Item getCrop() {
		return onion;
	}
}