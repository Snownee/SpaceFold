package snownee.spacefold.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.Unique;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfoReturnable;

import com.mojang.blaze3d.vertex.PoseStack;
import com.mojang.math.Axis;
import com.mojang.renderpearl.api.commands.RenderPass;

import net.minecraft.client.Minecraft;
import net.minecraft.client.multiplayer.ClientLevel;
import net.minecraft.client.renderer.SkyRenderer;
import net.minecraft.world.level.MoonPhase;
import snownee.spacefold.SpaceFoldClientConfig;
import snownee.spacefold.client.sky.FogVolume;
import snownee.spacefold.client.sky.ShootingStars;
import snownee.spacefold.dim.RoomManager;

@Mixin(SkyRenderer.class)
public abstract class SkyRendererMixin {
	@Inject(method = "renderSun", at = @At("HEAD"), cancellable = true)
	private void spacefold$hideSun(RenderPass renderPass, float rainBrightness, PoseStack poseStack, CallbackInfo ci) {
		if (spacefold$isRoomDimension()) {
			ci.cancel();
		}
	}

	@Inject(method = "renderMoon", at = @At("HEAD"), cancellable = true)
	private void spacefold$hideMoon(RenderPass renderPass, MoonPhase moonPhase, float rainBrightness, PoseStack poseStack, CallbackInfo ci) {
		if (spacefold$isRoomDimension()) {
			ci.cancel();
		}
	}

	@Inject(method = "shouldRenderDarkDisc", at = @At("HEAD"), cancellable = true)
	private void spacefold$hideDarkDisc(float deltaPartialTick, ClientLevel level, CallbackInfoReturnable<Boolean> cir) {
		if (RoomManager.isRoomDimension(level)) {
			cir.setReturnValue(false);
		}
	}

	@Inject(method = "renderSunMoonAndStars", at = @At("TAIL"))
	private void spacefold$renderShootingStars(
			RenderPass renderPass,
			PoseStack poseStack,
			float sunAngle,
			float moonAngle,
			float starAngle,
			MoonPhase moonPhase,
			float rainBrightness,
			float starBrightness,
			CallbackInfo ci) {
		if (!spacefold$isRoomDimension()) {
			return;
		}
		if (SpaceFoldClientConfig.roomFogVolume) {
			FogVolume.render(renderPass, poseStack, 1.0F);
		}
		if (SpaceFoldClientConfig.roomShootingStars) {
			poseStack.pushPose();
			poseStack.rotateDegrees(Axis.YP, -90.0F);
			poseStack.rotate(Axis.XP, starAngle);
			ShootingStars.render(renderPass, poseStack, starBrightness);
			poseStack.popPose();
		}
	}

	@Unique
	private static boolean spacefold$isRoomDimension() {
		ClientLevel level = Minecraft.getInstance().level;
		return level != null && RoomManager.isRoomDimension(level);
	}
}
