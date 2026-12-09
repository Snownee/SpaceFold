package snownee.spacefold.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Shadow;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import org.jspecify.annotations.Nullable;
import snownee.spacefold.client.ViewDetailsKey;

@Mixin(AbstractContainerScreen.class)
public abstract class AbstractContainerScreenMixin {
	@Shadow
	protected abstract @Nullable SlotWidget getHoveredSlot();

	@Inject(method = "containerTick", at = @At("TAIL"))
	private void spacefold$viewMaterials(CallbackInfo ci) {
		SlotWidget hoveredSlot = getHoveredSlot();
		ViewDetailsKey.tick(hoveredSlot == null ? null : hoveredSlot.slot());
	}
}
