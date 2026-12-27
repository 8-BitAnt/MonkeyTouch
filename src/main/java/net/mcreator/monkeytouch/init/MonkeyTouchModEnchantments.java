
/*
 *	MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.monkeytouch.init;

import net.minecraftforge.registries.RegistryObject;
import net.minecraftforge.registries.ForgeRegistries;
import net.minecraftforge.registries.DeferredRegister;

import net.minecraft.world.item.enchantment.Enchantment;

import net.mcreator.monkeytouch.enchantment.MonkeyTouchEnchantment;
import net.mcreator.monkeytouch.MonkeyTouchMod;

public class MonkeyTouchModEnchantments {
	public static final DeferredRegister<Enchantment> REGISTRY = DeferredRegister.create(ForgeRegistries.ENCHANTMENTS, MonkeyTouchMod.MODID);
	public static final RegistryObject<Enchantment> MONKEY_TOUCH = REGISTRY.register("monkey_touch", () -> new MonkeyTouchEnchantment());
}
