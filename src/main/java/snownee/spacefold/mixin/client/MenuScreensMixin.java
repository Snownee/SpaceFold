package snownee.spacefold.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.world.inventory.MenuType;
import snownee.spacefold.client.ClientScreens;

@Mixin(MenuScreens.class)
public class MenuScreensMixin {
	@Inject(method = "getConstructor", at = @At("RETURN"), cancellable = true)
	private static void spacefold$getConstructor(
			MenuType<?> type,
			CallbackInfoReturnable<MenuScreens.ScreenConstructor<?, ?>> cir) {
		if (cir.getReturnValue() != null) {
			return;
		}
		MenuScreens.ScreenConstructor<?, ?> constructor = ClientScreens.get(type);
		if (constructor != null) {
			cir.setReturnValue(constructor);
		}
	}
}
