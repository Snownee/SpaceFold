package snownee.spacefold.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import com.mojang.serialization.MapCodec;

import net.minecraft.client.renderer.special.SpecialModelRenderer;
import net.minecraft.client.renderer.special.SpecialModelRenderers;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import snownee.spacefold.SpaceFold;
import snownee.spacefold.client.paint.RepeaterPaintSpecialRenderer;

@Mixin(SpecialModelRenderers.class)
public class SpecialModelRenderersMixin {
	@Inject(method = "bootstrap", at = @At("TAIL"))
	private static void spacefold$bootstrap(
			WritableRegistry<MapCodec<? extends SpecialModelRenderer.Unbaked<?>>> registry,
			CallbackInfo ci) {
		Registry.register(registry, SpaceFold.id("repeater_paint"), RepeaterPaintSpecialRenderer.Unbaked.MAP_CODEC);
	}
}
