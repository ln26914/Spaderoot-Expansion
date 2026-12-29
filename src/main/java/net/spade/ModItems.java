package net.spade;

import net.minecraft.world.item.BlockItem;
import net.minecraft.world.item.Item;
import net.minecraft.world.level.block.Block;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModItems {
    public static final DeferredRegister<Item> ITEMS =
            DeferredRegister.create(ForgeRegistries.ITEMS, SpadeMod.ID);

    static {
        block(ModBlocks.END_DIRT);
        block(ModBlocks.COARSE_END_DIRT);
        block(ModBlocks.END_FARMLAND);
        block(ModBlocks.TITANIUM_BLOCK);
        simple("titanium_ingot");
        simple("raw_titanium");
        simple("copper_nugget");
    }

    private static void block(RegistryObject<Block> b) {
        ITEMS.register(b.getId().getPath(), () -> new BlockItem(b.get(), new Item.Properties()));
    }

    private static void simple(String name) {
        ITEMS.register(name, () -> new Item(new Item.Properties()));
    }
}
