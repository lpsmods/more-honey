package dev.lpsmods.morehoney.core;

import com.mrcrayfish.framework.api.registry.RegistryContainer;
import com.mrcrayfish.framework.api.registry.RegistryEntry;
import dev.lpsmods.morehoney.Constants;
import net.minecraft.network.chat.Component;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Items;

@RegistryContainer
public class ModCreativeModeTabs {
    public static final RegistryEntry<CreativeModeTab> MAIN;

    static {
        MAIN = RegistryEntry.creativeModeTab(ModUtils.id("main"), builder -> {
            builder.title(Component.translatable("itemGroup."+Constants.MOD_ID));
            builder.icon(() -> new ItemStack(Items.HONEYCOMB));
            builder.displayItems((params, output) -> {
                output.accept(ModItems.HONEY_COOKED_BEEF.get());
                output.accept(ModItems.HONEY_COOKED_CHICKEN.get());
                output.accept(ModItems.HONEY_COOKED_MUTTON.get());
                output.accept(ModItems.HONEY_COOKED_PORKCHOP.get());
                output.accept(ModItems.HONEY_COOKIE.get());
//                output.accept(ModItems.HONEY_LEMON_TEA.get());
//                output.accept(ModItems.HONEY_PANCAKES.get());
//                output.accept(ModItems.HONEY_SANDWICH.get());
//                output.accept(ModItems.HONEY_TOASTIE.get());
//                output.accept(ModItems.HONEY_WAFFLE.get());
            });
        });
    }
}
