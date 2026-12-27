
package net.mcreator.monkeytouch.item;

import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;

import net.mcreator.monkeytouch.init.MonkeyTouchModItems;
import net.mcreator.monkeytouch.init.MonkeyTouchModBlocks;

public class BananaPickaxeItem extends PickaxeItem {
	public BananaPickaxeItem() {
		super(new Tier() {
			public int getUses() {
				return 100;
			}

			public float getSpeed() {
				return 4f;
			}

			public float getAttackDamageBonus() {
				return 2f;
			}

			public int getLevel() {
				return 0;
			}

			public int getEnchantmentValue() {
				return 2;
			}

			public Ingredient getRepairIngredient() {
				return Ingredient.of(new ItemStack(MonkeyTouchModItems.BANANA_PICKAXE.get()), new ItemStack(MonkeyTouchModBlocks.BLOCK_OF_BANANAS.get()));
			}
		}, 1, -3f, new Item.Properties());
	}
}
