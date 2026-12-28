package net.mcreator.monkeytouch.init;

import net.minecraft.world.item.enchantment.Enchantment;
import net.minecraft.resources.ResourceLocation;
import net.minecraft.resources.ResourceKey;
import net.minecraft.core.registries.Registries;

import net.mcreator.monkeytouch.MonkeyTouchMod;

// the actual enchantment is in data/monkey_touch/enchantment/monkey_touch.json
public class MonkeyTouchModEnchantments {
	public static final ResourceKey<Enchantment> MONKEY_TOUCH = ResourceKey.create(Registries.ENCHANTMENT, ResourceLocation.fromNamespaceAndPath(MonkeyTouchMod.MODID, "monkey_touch"));
}
