package mariot7.xlfoodmod.items;

import java.util.List;

import mariot7.xlfoodmod.Main;
import mariot7.xlfoodmod.XLFoodModTab;
import mariot7.xlfoodmod.init.ItemListxlfoodmod;
import net.minecraft.advancements.CriteriaTriggers;
import net.minecraft.client.resources.I18n;
import net.minecraft.client.util.ITooltipFlag;
import net.minecraft.entity.EntityLivingBase;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.entity.player.EntityPlayerMP;
import net.minecraft.init.MobEffects;
import net.minecraft.item.EnumAction;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.stats.StatList;
import net.minecraft.util.text.TextFormatting;
import net.minecraft.world.World;
import net.minecraftforge.fml.relauncher.Side;
import net.minecraftforge.fml.relauncher.SideOnly;

public class SuperEnergyDrink extends ItemFood {

	protected String name;

	public SuperEnergyDrink(String name, int amount, float saturation, boolean isWolfFood) {
		super(amount, saturation, isWolfFood);
		this.setAlwaysEdible();
		this.setMaxStackSize(1);
		this.setCreativeTab(XLFoodModTab.tabXLFoodMod);
		this.name = name;
		setUnlocalizedName(name);
		setRegistryName(name);
	}

	public void registerItemModel() {
		Main.proxy.registerItemRenderer(this, 0, name);
	}

	/**
	 * Called when the player finishes using this Item (E.g. finishes eating.). Not called when the player stops using
	 * the Item before the action is complete.
	 */
	public ItemStack onItemUseFinish(ItemStack stack, World worldIn, EntityLivingBase entityLiving) {

		entityLiving.addPotionEffect(new PotionEffect(MobEffects.NIGHT_VISION, 3600, 2));
		entityLiving.addPotionEffect(new PotionEffect(MobEffects.SPEED, 3600, 0));
		entityLiving.addPotionEffect(new PotionEffect(MobEffects.HASTE, 3600, 0));
		entityLiving.addPotionEffect(new PotionEffect(MobEffects.STRENGTH, 3600, 2));
		entityLiving.addPotionEffect(new PotionEffect(MobEffects.JUMP_BOOST, 3600, 0));
		entityLiving.addPotionEffect(new PotionEffect(MobEffects.REGENERATION, 3600, 1));
		entityLiving.addPotionEffect(new PotionEffect(MobEffects.WATER_BREATHING, 3600, 1));
		entityLiving.addPotionEffect(new PotionEffect(MobEffects.INVISIBILITY, 3600, 2));

		if (!worldIn.isRemote) entityLiving.curePotionEffects(stack);
		if (entityLiving instanceof EntityPlayerMP)
		{
			EntityPlayerMP entityplayermp = (EntityPlayerMP)entityLiving;
			CriteriaTriggers.CONSUME_ITEM.trigger(entityplayermp, stack);
			entityplayermp.addStat(StatList.getObjectUseStats(this));
		}

		if (entityLiving instanceof EntityPlayer && !((EntityPlayer)entityLiving).capabilities.isCreativeMode)
		{
			stack.shrink(1);
		}

		return stack.isEmpty() ? new ItemStack(ItemListxlfoodmod.empty_can) : stack;
	}

    @SideOnly(Side.CLIENT)
    public void addInformation(ItemStack stack, World worldIn, List<String> tooltip, ITooltipFlag flagIn) {
		tooltip.add(I18n.format("superenergydrink.tooltip", TextFormatting.BLUE, TextFormatting.RESET));
		tooltip.add(I18n.format("superenergydrink2.tooltip", TextFormatting.BLUE, TextFormatting.RESET));
		tooltip.add(I18n.format("superenergydrink3.tooltip", TextFormatting.BLUE, TextFormatting.RESET));
		tooltip.add(I18n.format("superenergydrink4.tooltip", TextFormatting.BLUE, TextFormatting.RESET));
		tooltip.add(I18n.format("superenergydrink5.tooltip", TextFormatting.BLUE, TextFormatting.RESET));
		tooltip.add(I18n.format("superenergydrink6.tooltip", TextFormatting.BLUE, TextFormatting.RESET));
		tooltip.add(I18n.format("superenergydrink7.tooltip", TextFormatting.BLUE, TextFormatting.RESET));
		tooltip.add(I18n.format("superenergydrink8.tooltip", TextFormatting.BLUE, TextFormatting.RESET));
	}

	@Override
	public EnumAction getItemUseAction(ItemStack stack) {
		return EnumAction.DRINK;
	}
}