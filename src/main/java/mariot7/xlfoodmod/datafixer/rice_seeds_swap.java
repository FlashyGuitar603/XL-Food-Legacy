package mariot7.xlfoodmod.datafixer;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.datafix.IFixableData;

public class rice_seeds_swap implements IFixableData {

    public int getFixVersion()
    {
        return 1;
    }

    public NBTTagCompound fixTagCompound(NBTTagCompound compound)
    {
        if ("xlfoodmod:rice_seeds".equals(compound.getString("id")))
        {
            compound.setString("id", "xlfoodmod:rice");
        }

        return compound;
    }
}