package net.mcreator.monkeytouch;

import net.neoforged.fml.common.Mod;
import net.neoforged.bus.api.IEventBus;

import net.mcreator.monkeytouch.init.MonkeyTouchModTabs;
import net.mcreator.monkeytouch.init.MonkeyTouchModItems;
import net.mcreator.monkeytouch.init.MonkeyTouchModBlocks;

@Mod(MonkeyTouchMod.MODID)
public class MonkeyTouchMod {
	public static final String MODID = "monkey_touch";

	public MonkeyTouchMod(IEventBus modEventBus) {
		MonkeyTouchModBlocks.REGISTRY.register(modEventBus);
		MonkeyTouchModItems.REGISTRY.register(modEventBus);
		MonkeyTouchModTabs.REGISTRY.register(modEventBus);
	}
}
