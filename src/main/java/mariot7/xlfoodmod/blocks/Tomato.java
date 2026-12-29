package mariot7.xlfoodmod.blocks;

import net.minecraft.item.Item;

import static mariot7.xlfoodmod.init.ItemListxlfoodmod.*;

public class Tomato extends Crops {

	public Tomato(String name) {
        super(name);
	}

	@Override
	public Item getSeed() {
		return tomato_seeds;
	}

	@Override
	public Item getCrop() {
		return tomato;
	}
}