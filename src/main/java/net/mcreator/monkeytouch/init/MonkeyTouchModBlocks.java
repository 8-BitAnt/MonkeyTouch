package net.mcreator.monkeytouch.init;

import net.neoforged.neoforge.registries.DeferredRegister;
import net.neoforged.neoforge.registries.DeferredBlock;

import net.minecraft.world.level.block.Block;

import net.mcreator.monkeytouch.block.BlockOfNetheriteInfusedBananasBlock;
import net.mcreator.monkeytouch.block.BlockOfBananaBlock;
import net.mcreator.monkeytouch.MonkeyTouchMod;

public class MonkeyTouchModBlocks {
	public static final DeferredRegister.Blocks REGISTRY = DeferredRegister.createBlocks(MonkeyTouchMod.MODID);
	public static final DeferredBlock<Block> BLOCK_OF_BANANAS = REGISTRY.register("block_of_bananas", () -> new BlockOfBananaBlock());
	public static final DeferredBlock<Block> BLOCK_OF_NETHERITE_INFUSED_BANANAS = REGISTRY.register("block_of_netherite_infused_bananas", () -> new BlockOfNetheriteInfusedBananasBlock());
}
