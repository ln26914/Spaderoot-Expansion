package net.spade;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.level.block.Blocks;
import net.minecraft.world.level.block.state.BlockBehaviour.Properties;
import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.RegistryObject;

public class ModBlocks {
    public static final DeferredRegister<Block> BLOCKS =
            DeferredRegister.create(ForgeRegistries.BLOCKS, SpadeMod.ID);

    public static final RegistryObject<Block> END_DIRT = BLOCKS.register("end_dirt",
            () -> new TillableBlock(Properties.copy(Blocks.DIRT), false));
    public static final RegistryObject<Block> COARSE_END_DIRT = BLOCKS.register("coarse_end_dirt",
            () -> new TillableBlock(Properties.copy(Blocks.COARSE_DIRT), true));
    public static final RegistryObject<Block> END_FARMLAND = BLOCKS.register("end_farmland",
            () -> new EndFarmBlock(Properties.copy(Blocks.FARMLAND)));
    public static final RegistryObject<Block> TITANIUM_BLOCK = BLOCKS.register("titanium_block",
            () -> new Block(Properties.copy(Blocks.IRON_BLOCK)));
}
