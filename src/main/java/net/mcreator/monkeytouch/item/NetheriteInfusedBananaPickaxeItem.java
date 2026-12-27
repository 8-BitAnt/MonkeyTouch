
package net.mcreator.monkeytouch.item;

import net.minecraft.world.item.crafting.Ingredient;
import net.minecraft.world.item.Tier;
import net.minecraft.world.item.PickaxeItem;
import net.minecraft.world.item.ItemStack;
import net.minecraft.world.item.Item;

import net.mcreator.monkeytouch.init.MonkeyTouchModItems;
import net.mcreator.monkeytouch.init.MonkeyTouchModBlocks;

public class NetheriteInfusedBananaPickaxeItem extends PickaxeItem {
	public NetheriteInfusedBananaPickaxeItem() {
		super(new Tier() {
			public int getUses() {
				return 4062;
			}

			public float getSpeed() {
				return 6f;
			}

			public float getAttackDamageBonus() {
				return 2f;
			}

			public int getLevel() {
				return 4;
			}

			public int getEnchantmentValue() {
				return 2;
			}

			public Ingredient getRepairIngredient() {
				return Ingredient.of(new ItemStack(MonkeyTouchModBlocks.BLOCK_OF_NETHERITE_INFUSED_BANANAS.get()), new ItemStack(MonkeyTouchModItems.NETHERITE_INFUSED_BANANA_PICKAXE.get()));
			}
		}, 1, -3f, new Item.Properties());
	}
}
