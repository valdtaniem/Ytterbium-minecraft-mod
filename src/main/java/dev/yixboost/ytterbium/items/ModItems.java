package dev.yixboost.ytterbium.items;

import dev.yixboost.ytterbium.Ytterbium;
import net.fabricmc.fabric.api.itemgroup.v1.ItemGroupEvents;
import net.fabricmc.fabric.api.registry.CompostingChanceRegistry;
import net.fabricmc.fabric.api.registry.FuelRegistryEvents;
import net.minecraft.item.Item;
import net.minecraft.item.ToolMaterial;
import net.minecraft.registry.Registries;
import net.minecraft.registry.Registry;
import net.minecraft.registry.RegistryKey;
import net.minecraft.registry.tag.BlockTags;
import net.minecraft.registry.tag.TagKey;
import net.minecraft.util.Identifier;
import net.minecraft.registry.RegistryKeys;
import net.minecraft.item.ItemGroups;
import java.util.function.Function;

public class ModItems {

    public static final TagKey<Item> REPAIRS_YTTERBIUM_ARMOR =
            TagKey.of(RegistryKeys.ITEM, Identifier.of(Ytterbium.MOD_ID, "repairs_guidite_armor"));

    public static final ToolMaterial YTTERBIUM_TOOL_MATERIAL = new ToolMaterial(
            BlockTags.INCORRECT_FOR_DIAMOND_TOOL,
            455,
            5.0F,
            1.5F,
            22,
            REPAIRS_YTTERBIUM_ARMOR
    );

    public static final Item YTTERBIUM =
            register("ytterbium", Item::new, new Item.Settings());

    public static final Item YTTERBIUM_POWDER =
            register("ytterbium_powder", Item::new, new Item.Settings());

    public static final Item YTTERBIUM_STAFF =
            register("ytterbium_staff", YtterbiumStaff::new, new Item.Settings().maxCount(1));

    public static <T extends Item> T register(String name, Function<Item.Settings, T> factory, Item.Settings settings) {
        Identifier id = Identifier.of(Ytterbium.MOD_ID, name);
        RegistryKey<Item> key = RegistryKey.of(RegistryKeys.ITEM, id);
        return Registry.register(Registries.ITEM, key, factory.apply(settings.registryKey(key)));
    }

    public static void initialize() {
        ItemGroupEvents.modifyEntriesEvent(ItemGroups.NATURAL)
                .register(entries -> entries.add(YTTERBIUM.getDefaultStack()));

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.INGREDIENTS)
                .register(entries -> entries.add(YTTERBIUM_POWDER.getDefaultStack()));

        ItemGroupEvents.modifyEntriesEvent(ItemGroups.COMBAT)
                .register(entries -> entries.add(YTTERBIUM_STAFF.getDefaultStack()));

        CompostingChanceRegistry.INSTANCE.add(YTTERBIUM_POWDER, 0.25f);

        FuelRegistryEvents.BUILD.register((builder, context) -> {
            builder.add(YTTERBIUM_POWDER, 20 * 20);
        });
    }
}