package mariot7.xlfoodmod.datafixer;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.datafix.IFixableData;

public class vanilla_extract_swap implements IFixableData {

    public int getFixVersion()
    {
        return 1;
    }

    public NBTTagCompound fixTagCompound(NBTTagCompound compound)
    {
        if ("xlfoodmod:vanilla_extract".equals(compound.getString("id")))
        {
            compound.setString("id", "xlfoodmod:vanilla_cream");
        }

        return compound;
    }
}