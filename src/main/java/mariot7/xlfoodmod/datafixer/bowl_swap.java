package mariot7.xlfoodmod.datafixer;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.datafix.IFixableData;

public class bowl_swap implements IFixableData {

    public int getFixVersion()
    {
        return 1;
    }

    public NBTTagCompound fixTagCompound(NBTTagCompound compound)
    {
        if ("xlfoodmod:bowl".equals(compound.getString("id")))
        {
            compound.setString("id", "minecraft:bowl");
        }

        return compound;
    }
}