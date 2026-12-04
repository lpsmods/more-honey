package dev.lpsmods.morehoney.core;

import com.mrcrayfish.framework.api.registry.RegistryContainer;
import com.mrcrayfish.framework.api.registry.RegistryEntry;
import dev.lpsmods.morehoney.item.MoreHoneyFoodComponents;
import dev.lpsmods.morehoney.item.MoreHoneyItem;
import net.minecraft.world.item.Item;

import java.util.function.Supplier;

@RegistryContainer
public class ModItems {
    // Create Items
    public static final RegistryEntry<Item> HONEY_COOKED_BEEF;
    public static final RegistryEntry<Item> HONEY_COOKED_CHICKEN;
    public static final RegistryEntry<Item> HONEY_COOKED_MUTTON;
    public static final RegistryEntry<Item> HONEY_COOKED_PORKCHOP;
    public static final RegistryEntry<Item> HONEY_COOKIE;
//    public static final RegistryEntry<Item> HONEY_LEMON_TEA;
//    public static final RegistryEntry<Item> HONEY_PANCAKES;
//    public static final RegistryEntry<Item> HONEY_SANDWICH;
//    public static final RegistryEntry<Item> HONEY_TOASTIE;
//    public static final RegistryEntry<Item> HONEY_WAFFLE;

    private static RegistryEntry<Item> createItem(String name, Supplier<Item> item) {
        return RegistryEntry.item(ModUtils.id(name), item);
    }

    static {
        // Vanilla
        HONEY_COOKED_BEEF = createItem("honey_cooked_beef", () -> new MoreHoneyItem(new Item.Properties().food(MoreHoneyFoodComponents.HONEY_COOKED_BEEF)));
        HONEY_COOKED_CHICKEN = createItem("honey_cooked_chicken", () -> new MoreHoneyItem(new Item.Properties().food(MoreHoneyFoodComponents.HONEY_COOKED_CHICKEN)));
        HONEY_COOKED_MUTTON = createItem("honey_cooked_mutton", () -> new MoreHoneyItem(new Item.Properties().food(MoreHoneyFoodComponents.HONEY_COOKED_MUTTON)));
        HONEY_COOKED_PORKCHOP = createItem("honey_cooked_porkchop",  () -> new MoreHoneyItem(new Item.Properties().food(MoreHoneyFoodComponents.HONEY_COOKED_PORKCHOP)));
        HONEY_COOKIE = createItem("honey_cookie", () -> new MoreHoneyItem(new Item.Properties().food(MoreHoneyFoodComponents.HONEY_COOKIE)));

        // Lot's More Food
//        HONEY_PdANCAKES = createItem("honey_pancakes", () -> new MoreHoneyItem(new Item.Properties().food(MoreFoodComponents.PANCAKES)));
//        HONEY_LEMON_TEA = createItem("honey_lemon_tea", () -> new HoneyLemonTeaItem(new Item.Properties().stacksTo(16).food(MoreFoodComponents.HOT_BEVERAGE).recipeRemainder(MoreFoodItems.HOT_BEVERAGE_CUP)));
//        HONEY_SANDWICH = createItem("honey_sandwich", () -> new MoreHoneyItem(new Item.Properties().food(MoreHoneyFoodComponents.HONEY_SANDWICH)));
//        HONEY_TOASTIE = createItem("honey_toastie", () -> new MoreHoneyItem(new Item.Properties().food(MoreFoodComponents.CHEESE_TOASTIE)));
//        HONEY_WAFFLE = createItem("honey_waffle", () -> new MoreHoneyItem(new Item.Properties().food(MoreFoodComponents.WAFFLE)));
    }
}
