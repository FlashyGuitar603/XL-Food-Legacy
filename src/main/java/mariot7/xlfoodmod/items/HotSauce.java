package mariot7.xlfoodmod.items;

import mariot7.xlfoodmod.Main;
import mariot7.xlfoodmod.XLFoodModTab;
import net.minecraft.entity.player.EntityPlayer;
import net.minecraft.init.Items;
import net.minecraft.item.EnumAction;
import net.minecraft.item.Item;
import net.minecraft.item.ItemFood;
import net.minecraft.item.ItemStack;
import net.minecraft.world.World;

public class HotSauce extends ItemFood {

    protected String name;

    public HotSauce(String name, int amount, float saturation, boolean isWolfFood) {
        super(amount, saturation, isWolfFood);
        this.setAlwaysEdible();
        this.setCreativeTab(XLFoodModTab.tabXLFoodMod);
        this.name = name;
        setUnlocalizedName(name);
        setRegistryName(name);
    }

    public void registerItemModel() {
        Main.proxy.registerItemRenderer(this, 0, name);
    }

    @Override
    public Item getContainerItem() {
        return Items.GLASS_BOTTLE;
    }

    @Override
    public boolean hasContainerItem() {
        return Items.GLASS_BOTTLE != null;
    }

    protected void onFoodEaten(ItemStack itemstack, World world, EntityPlayer player) {
        player.setFire(30);
        //player.inventory.addItemStackToInventory(new ItemStack(Items.GLASS_BOTTLE));
    }

    @Override
    public EnumAction getItemUseAction(ItemStack stack) {
        return EnumAction.DRINK;
    }
}