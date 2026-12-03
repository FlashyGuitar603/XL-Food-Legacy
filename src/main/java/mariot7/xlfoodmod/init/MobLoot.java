package mariot7.xlfoodmod.init;

import com.google.common.collect.ImmutableList;
import mariot7.xlfoodmod.Reference;
import net.minecraft.util.ResourceLocation;
import net.minecraft.world.storage.loot.*;
import net.minecraft.world.storage.loot.conditions.LootCondition;
import net.minecraftforge.event.LootTableLoadEvent;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.fml.common.eventhandler.SubscribeEvent;
import java.util.List;

//import static mariot7.xlfoodmod.config.Configurationxlfoodmod.MiscConfigs.*;

// Some code borrowed from reliquary
@Mod.EventBusSubscriber(modid = Reference.MOD_ID)
public class MobLoot {

    public static boolean squidDrops = true;

    private static final List<String> ENTITY_TABLES = ImmutableList.of("squid");

    public static void init() {
        if(squidDrops) {
            for(String s : ENTITY_TABLES) {
                LootTableList.register(new ResourceLocation(Reference.MOD_ID, "inject/entities/" + s));
            }
        }
    }

    @SubscribeEvent
    public static void lootLoad(LootTableLoadEvent evt) {
        String entities_prefix = "minecraft:entities/";
        String name = evt.getName().toString();

        if(name.startsWith(entities_prefix) && ENTITY_TABLES.contains(name.substring(entities_prefix.length()))) {
            String file = name.substring("minecraft:".length());
            evt.getTable().addPool(getInjectPool(file));
        }
    }

    private static LootPool getInjectPool(String entryName) {
        return new LootPool(new LootEntry[] {getInjectEntry(entryName)}, new LootCondition[0], new RandomValueRange(1), new RandomValueRange(0, 1), "xlfoodmod_inject_pool");
    }

    private static LootEntryTable getInjectEntry(String name) {
        return new LootEntryTable(new ResourceLocation(Reference.MOD_ID, "inject/" + name), 1, 0, new LootCondition[0], "xlfoodmod_inject_entry");
    }
}