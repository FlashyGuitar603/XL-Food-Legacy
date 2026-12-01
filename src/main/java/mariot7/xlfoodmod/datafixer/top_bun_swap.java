package mariot7.xlfoodmod.datafixer;

import net.minecraft.nbt.NBTTagCompound;
import net.minecraft.util.datafix.IFixableData;

public class top_bun_swap implements IFixableData {

    public int getFixVersion()
    {
        return 1;
    }

    public NBTTagCompound fixTagCompound(NBTTagCompound compound)
    {
        if ("xlfoodmod:top_bun".equals(compound.getString("id")))
        {
            compound.setString("id", "xlfoodmod:burger_buns");
        }

        return compound;
    }
}