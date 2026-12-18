package net.lightglow.encumbered.mixin;

import net.lightglow.encumbered.ModItemTags;
import net.minecraft.entity.ItemEntity;
import net.minecraft.entity.player.PlayerEntity;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(ItemEntity.class)
public abstract class ExampleMixin {

	@Inject(at = @At(value = "INVOKE", target = "Lnet/minecraft/item/ItemStack;getCount()I"), method = "onPlayerCollision", cancellable = true)
	private void init(PlayerEntity player, CallbackInfo info) {
		if (player.getInventory().encumbered$containsEncumbered(ModItemTags.ENCUMBERING_STONE)) {
			info.cancel();
		}
	}
}