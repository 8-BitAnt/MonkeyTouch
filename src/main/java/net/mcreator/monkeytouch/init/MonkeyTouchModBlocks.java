
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.monkeytouch.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;

import net.mcreator.monkeytouch.block.BlockOfNetheriteInfusedBananasBlock;
import net.mcreator.monkeytouch.block.BlockOfBananaBlock;
import net.mcreator.monkeytouch.MonkeyTouchMod;

public class MonkeyTouchModBlocks {
	public static final DeferredRegister<Block> REGISTRY = DeferredRegister.create(ForgeRegistries.BLOCKS, MonkeyTouchMod.MODID);
	public static final RegistryObject<Block> BLOCK_OF_BANANAS = REGISTRY.register("block_of_bananas", () -> new BlockOfBananaBlock());
	public static final RegistryObject<Block> BLOCK_OF_NETHERITE_INFUSED_BANANAS = REGISTRY.register("block_of_netherite_infused_bananas", () -> new BlockOfNetheriteInfusedBananasBlock());
	// Start of user code block custom blocks
	// End of user code block custom blocks
}
