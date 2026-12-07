package snownee.spacefold.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;

import com.llamalad7.mixinextras.injector.wrapoperation.Operation;
import com.llamalad7.mixinextras.injector.wrapoperation.WrapOperation;
import com.llamalad7.mixinextras.sugar.Local;

import net.minecraft.client.Minecraft;
import net.minecraft.client.renderer.LevelRenderer;
import net.minecraft.client.renderer.state.level.BlockOutlineRenderState;
import net.minecraft.util.ARGB;
import snownee.spacefold.CoreModule;

@Mixin(LevelRenderer.class)
public abstract class LevelRendererMixin {
	@WrapOperation(method = "submitBlockOutline", at = @At(value = "INVOKE", target = "Lnet/minecraft/util/ARGB;black(I)I"))
	private int spacefold$applyCustomOutlineColor(int alpha, Operation<Integer> original, @Local BlockOutlineRenderState state) {
		Minecraft minecraft = Minecraft.getInstance();
		if (!state.highContrast() && minecraft.level != null
				&& minecraft.level.getBlockState(state.pos()).is(CoreModule.CHAMBER_WINDOWS)) {
			return ARGB.white(102);
		}
		return original.call(alpha);
	}
}
