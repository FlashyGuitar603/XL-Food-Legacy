package mariot7.xlfoodmod.blocks;

import java.util.ArrayList;
import java.util.Random;

import mariot7.xlfoodmod.Main;
import mariot7.xlfoodmod.Reference;
import mariot7.xlfoodmod.XLFoodModTab;
import mariot7.xlfoodmod.config.Configurationxlfoodmod;
import mariot7.xlfoodmod.init.BlockListxlfoodmod;
import mariot7.xlfoodmod.init.ItemListxlfoodmod;
import net.minecraft.block.BlockBush;
import net.minecraft.block.IGrowable;
import net.minecraft.block.SoundType;
import net.minecraft.block.material.Material;
import net.minecraft.block.state.IBlockState;
import net.minecraft.item.Item;
import net.minecraft.item.ItemBlock;
import net.minecraft.item.ItemStack;
import net.minecraft.util.math.AxisAlignedBB;
import net.minecraft.util.math.BlockPos;
import net.minecraft.world.IBlockAccess;
import net.minecraft.world.World;

public class Grass extends BlockBush  implements IGrowable {

	protected String name;
	public static final AxisAlignedBB GRASS_AABB = new AxisAlignedBB(0.09999999403953552D, 0.0D, 0.09999999403953552D, 0.8999999761581421D, 0.800000011920929D, 0.8999999761581421D);

	public Grass(String name, Material material, float hardness, float resistance) {
		super(material);
		this.setCreativeTab(XLFoodModTab.tabXLFoodMod);
		this.setHardness(hardness);
		this.setResistance(resistance);
		this.setSoundType(SoundType.PLANT);
		this.name = name;
		setUnlocalizedName(Reference.MOD_ID + name);
		setRegistryName(name);
	}

	@Override
	public AxisAlignedBB getBoundingBox(IBlockState state, IBlockAccess source, BlockPos pos)
	{
		return GRASS_AABB;
	}

    public boolean isFullCube()
    {
        return false;
    }

    public boolean isOpaqueCube()
    {
        return false;
    }

    public boolean shouldSideBeRendered()
    {
    	return false;
    }

    public void registerItemModel(Item itemBlock) {
		Main.proxy.registerItemRenderer(itemBlock, 0, name);
	}

	public Item createItemBlock() {
		return new ItemBlock(this).setRegistryName(getRegistryName());
	}

	@Override
	public ArrayList getDrops(IBlockAccess world, BlockPos pos, IBlockState blockstate, int fortune) {
	    ArrayList drops = new ArrayList();
		if (RANDOM.nextFloat() < Configurationxlfoodmod.grassgeneration.orangesaplingchance) {
			drops.add(new ItemStack(Item.getItemFromBlock(BlockListxlfoodmod.orange_sapling)));
		}
	    if (RANDOM.nextFloat() < Configurationxlfoodmod.grassgeneration.ricechance) {
	    	drops.add(new ItemStack(ItemListxlfoodmod.rice));
	    }
	    if (RANDOM.nextFloat() < Configurationxlfoodmod.grassgeneration.pepperchance) {
	    	drops.add(new ItemStack(ItemListxlfoodmod.pepper_seeds));
	    }
	    if (RANDOM.nextFloat() < Configurationxlfoodmod.grassgeneration.cornchance) {
	    	drops.add(new ItemStack(ItemListxlfoodmod.corn_seeds));
	    }
	    if (RANDOM.nextFloat() < Configurationxlfoodmod.grassgeneration.cucumberchance) {
	    	drops.add(new ItemStack(ItemListxlfoodmod.cucumber_seeds));
	    }
	    if (RANDOM.nextFloat() < Configurationxlfoodmod.grassgeneration.lettucechance) {
			drops.add(new ItemStack(ItemListxlfoodmod.lettuce_seeds));
	    }
	    if (RANDOM.nextFloat() < Configurationxlfoodmod.grassgeneration.onionchance) {
	    	drops.add(new ItemStack(ItemListxlfoodmod.onion));
	    }
	    if (RANDOM.nextFloat() < Configurationxlfoodmod.grassgeneration.tomatochance) {
			drops.add(new ItemStack(ItemListxlfoodmod.tomato_seeds));
	    }
	    if (RANDOM.nextFloat() < Configurationxlfoodmod.grassgeneration.strawberrychance) {
	    	drops.add(new ItemStack(ItemListxlfoodmod.strawberry_seeds));
	    }
	    return drops;
	}

	public boolean canGrow(World worldIn, BlockPos pos, IBlockState state, boolean isClient) {
		return true;
	}

	public void grow(World worldIn, Random rand, BlockPos pos, IBlockState state)
	{
		spawnAsEntity(worldIn, pos, new ItemStack(this, 1, state.getBlock().getMetaFromState(state)));
	}

	public boolean canUseBonemeal(World worldIn, Random rand, BlockPos pos, IBlockState state)
	{
		return true;
	}
}