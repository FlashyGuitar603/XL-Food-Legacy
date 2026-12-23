package mariot7.xlfoodmod.init;

import mariot7.xlfoodmod.plugin.Forestry;
import mariot7.xlfoodmod.plugin.Thermal;
import net.minecraftforge.fml.common.Loader;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;

//import static mariot7.xlfoodmod.config.Configurationxlfoodmod.MiscConfigs.*;

public class Plugins {

    // Of course, I'm ripping code I wrote for Tropicraft Legacy and you can't stop me.

    public static boolean thermalPlugin = true;
    public static boolean forestryPlugin = true;

    @SubscribeEvent
    public static void preInit() {

        // IF the mod in question is present AND IF its respective module is enabled in the configs then enable its compatibility module.

        if (Loader.isModLoaded("thermalexpansion") && thermalPlugin) Thermal.preInit();
        if (Loader.isModLoaded("forestry") && forestryPlugin) Forestry.preInit();

        //if (Loader.isModLoaded("") && ) .preInit();
    }

    public static void init() {
        if (Loader.isModLoaded("thermalexpansion") && thermalPlugin) Thermal.init();
        if (Loader.isModLoaded("forestry") && forestryPlugin) Forestry.init();

        //if (Loader.isModLoaded("") && ) .init();
    }

    public static void postInit() {
        if (Loader.isModLoaded("thermalexpansion") && thermalPlugin) Thermal.postInit();
        if (Loader.isModLoaded("forestry") && forestryPlugin) Forestry.postInit();

        //if (Loader.isModLoaded("") && ) .postInit();
    }
}
