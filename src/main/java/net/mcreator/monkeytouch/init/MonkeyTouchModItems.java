
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.monkeytouch.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.level.block.Block;
import net.minecraft.world.item.Item;
import net.minecraft.world.item.BlockItem;

import net.mcreator.monkeytouch.item.NetheriteInfusedBananaPickaxeItem;
import net.mcreator.monkeytouch.item.NetheriteInfusedBananaNuggetItem;
import net.mcreator.monkeytouch.item.NetheriteInfusedBananaItem;
import net.mcreator.monkeytouch.item.NetheriteInfusedBananaArmorItem;
import net.mcreator.monkeytouch.item.BananaPickaxeItem;
import net.mcreator.monkeytouch.item.BananaItem;
import net.mcreator.monkeytouch.item.BananaArmorItem;
import net.mcreator.monkeytouch.MonkeyTouchMod;

public class MonkeyTouchModItems {
	public static final DeferredRegister<Item> REGISTRY = DeferredRegister.create(ForgeRegistries.ITEMS, MonkeyTouchMod.MODID);
	public static final RegistryObject<Item> BANANA = REGISTRY.register("banana", () -> new BananaItem());
	public static final RegistryObject<Item> BLOCK_OF_BANANAS = block(MonkeyTouchModBlocks.BLOCK_OF_BANANAS);
	public static final RegistryObject<Item> NETHERITE_INFUSED_BANANA = REGISTRY.register("netherite_infused_banana", () -> new NetheriteInfusedBananaItem());
	public static final RegistryObject<Item> BLOCK_OF_NETHERITE_INFUSED_BANANAS = block(MonkeyTouchModBlocks.BLOCK_OF_NETHERITE_INFUSED_BANANAS);
	public static final RegistryObject<Item> BANANA_PICKAXE = REGISTRY.register("banana_pickaxe", () -> new BananaPickaxeItem());
	public static final RegistryObject<Item> NETHERITE_INFUSED_BANANA_PICKAXE = REGISTRY.register("netherite_infused_banana_pickaxe", () -> new NetheriteInfusedBananaPickaxeItem());
	public static final RegistryObject<Item> NETHERITE_INFUSED_BANANA_NUGGET = REGISTRY.register("netherite_infused_banana_nugget", () -> new NetheriteInfusedBananaNuggetItem());
	public static final RegistryObject<Item> BANANA_ARMOR_HELMET = REGISTRY.register("banana_armor_helmet", () -> new BananaArmorItem.Helmet());
	public static final RegistryObject<Item> BANANA_ARMOR_CHESTPLATE = REGISTRY.register("banana_armor_chestplate", () -> new BananaArmorItem.Chestplate());
	public static final RegistryObject<Item> BANANA_ARMOR_LEGGINGS = REGISTRY.register("banana_armor_leggings", () -> new BananaArmorItem.Leggings());
	public static final RegistryObject<Item> BANANA_ARMOR_BOOTS = REGISTRY.register("banana_armor_boots", () -> new BananaArmorItem.Boots());
	public static final RegistryObject<Item> NETHERITE_INFUSED_BANANA_ARMOR_HELMET = REGISTRY.register("netherite_infused_banana_armor_helmet", () -> new NetheriteInfusedBananaArmorItem.Helmet());
	public static final RegistryObject<Item> NETHERITE_INFUSED_BANANA_ARMOR_CHESTPLATE = REGISTRY.register("netherite_infused_banana_armor_chestplate", () -> new NetheriteInfusedBananaArmorItem.Chestplate());
	public static final RegistryObject<Item> NETHERITE_INFUSED_BANANA_ARMOR_LEGGINGS = REGISTRY.register("netherite_infused_banana_armor_leggings", () -> new NetheriteInfusedBananaArmorItem.Leggings());
	public static final RegistryObject<Item> NETHERITE_INFUSED_BANANA_ARMOR_BOOTS = REGISTRY.register("netherite_infused_banana_armor_boots", () -> new NetheriteInfusedBananaArmorItem.Boots());

	// Start of user code block custom items
	// End of user code block custom items
	private static RegistryObject<Item> block(RegistryObject<Block> block) {
		return REGISTRY.register(block.getId().getPath(), () -> new BlockItem(block.get(), new Item.Properties()));
	}
}
