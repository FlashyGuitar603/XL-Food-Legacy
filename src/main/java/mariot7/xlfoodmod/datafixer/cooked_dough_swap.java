package mariot7.xlfoodmod.datafixer;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.datafix.IFixableData;

public class cooked_dough_swap implements IFixableData {

    public int getFixVersion()
    {
        return 1;
    }

    public NBTTagCompound fixTagCompound(NBTTagCompound compound)
    {
        if ("xlfoodmod:cooked_dough".equals(compound.getString("id")))
        {
            compound.setString("id", "xlfoodmod:dough");
        }

        return compound;
    }
}