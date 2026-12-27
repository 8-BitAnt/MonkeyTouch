
/*
 *    MCreator note: This file will be REGENERATED on each build.
 */
package net.mcreator.monkeytouch.init;

import net.minecraftforge.registries.DeferredRegister;
import net.minecraftforge.fml.common.Mod;
import net.minecraftforge.eventbus.api.SubscribeEvent;
import net.minecraftforge.event.BuildCreativeModeTabContentsEvent;

import net.minecraft.world.item.CreativeModeTabs;
import net.minecraft.world.item.CreativeModeTab;
import net.minecraft.core.registries.Registries;

import net.mcreator.monkeytouch.MonkeyTouchMod;

@Mod.EventBusSubscriber(bus = Mod.EventBusSubscriber.Bus.MOD)
public class MonkeyTouchModTabs {
	public static final DeferredRegister<CreativeModeTab> REGISTRY = DeferredRegister.create(Registries.CREATIVE_MODE_TAB, MonkeyTouchMod.MODID);

	@SubscribeEvent
	public static void buildTabContentsVanilla(BuildCreativeModeTabContentsEvent tabData) {
		if (tabData.getTabKey() == CreativeModeTabs.FOOD_AND_DRINKS) {
			tabData.accept(MonkeyTouchModItems.BANANA.get());
			tabData.accept(MonkeyTouchModItems.NETHERITE_INFUSED_BANANA.get());
			tabData.accept(MonkeyTouchModItems.NETHERITE_INFUSED_BANANA_NUGGET.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.TOOLS_AND_UTILITIES) {
			tabData.accept(MonkeyTouchModItems.BANANA_PICKAXE.get());
			tabData.accept(MonkeyTouchModItems.NETHERITE_INFUSED_BANANA_PICKAXE.get());
		} else if (tabData.getTabKey() == CreativeModeTabs.COMBAT) {
			tabData.accept(MonkeyTouchModItems.BANANA_ARMOR_HELMET.get());
			tabData.accept(MonkeyTouchModItems.BANANA_ARMOR_CHESTPLATE.get());
			tabData.accept(MonkeyTouchModItems.BANANA_ARMOR_LEGGINGS.get());
			tabData.accept(MonkeyTouchModItems.BANANA_ARMOR_BOOTS.get());
			tabData.accept(MonkeyTouchModItems.NETHERITE_INFUSED_BANANA_ARMOR_HELMET.get());
			tabData.accept(MonkeyTouchModItems.NETHERITE_INFUSED_BANANA_ARMOR_CHESTPLATE.get());
			tabData.accept(MonkeyTouchModItems.NETHERITE_INFUSED_BANANA_ARMOR_LEGGINGS.get());
			tabData.accept(MonkeyTouchModItems.NETHERITE_INFUSED_BANANA_ARMOR_BOOTS.get());
		}
	}
}
