package mariot7.xlfoodmod.datafixer;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.datafix.IFixableData;

import java.lang.reflect.Array;

public class bottom_bun_swap implements IFixableData {

    public int getFixVersion()
    {
        return 1;
    }

    //public Array[] swap_list = new Array[];

    public NBTTagCompound fixTagCompound(NBTTagCompound compound)
    {
        if ("xlfoodmod:bottom_bun".equals(compound.getString("id")))
        {
            compound.setString("id", "xlfoodmod:burger_buns");
        }

        return compound;
    }
}