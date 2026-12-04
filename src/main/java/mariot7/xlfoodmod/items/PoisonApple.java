package mariot7.xlfoodmod.items;

import mariot7.xlfoodmod.Main;
import mariot7.xlfoodmod.XLFoodModTab;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.MobEffects;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.potion.PotionEffect;
import net.minecraft.world.World;

public class PoisonApple extends ItemFood {

    protected String name;

    public PoisonApple(String name, int amount, float saturation, boolean isWolfFood) {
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

    public void onFoodEaten(ItemStack stack, World world, EntityPlayer player) {
        player.addPotionEffect(new PotionEffect(MobEffects.POISON, 900, 0));
        //chat message "Ha! You have eaten a Poison Apple! You are poisoned!"
    }
}