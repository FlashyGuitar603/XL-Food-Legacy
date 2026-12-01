package mariot7.xlfoodmod.datafixer;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.datafix.IFixableData;

public class raw_corn_swap implements IFixableData {

    public int getFixVersion()
    {
        return 1;
    }

    public NBTTagCompound fixTagCompound(NBTTagCompound compound)
    {
        if ("xlfoodmod:raw_corn".equals(compound.getString("id")))
        {
            compound.setString("id", "xlfoodmod:corn");
        }

        return compound;
    }
}