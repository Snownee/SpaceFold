package snownee.spacefold.client.sky;

import java.util.Objects;

import com.mojang.renderpearl.api.textures.GpuTextureView;

import net.minecraft.client.Minecraft;

/**
 * 房间天空自绘的渲染目标。世界天空 pass 里 override 为 null，直接写主渲染目标；
 * 在 GUI 的 picture-in-picture 渲染中 override 指向离屏纹理，天空便画进该纹理。
 */
public final class SkyTarget {
	private static GpuTextureView overrideColor;
	private static GpuTextureView overrideDepth;

	private SkyTarget() {
	}

	public static void setOverride(GpuTextureView color, GpuTextureView depth) {
		overrideColor = color;
		overrideDepth = depth;
	}

	public static void clearOverride() {
		overrideColor = null;
		overrideDepth = null;
	}

	public static GpuTextureView color(Minecraft minecraft) {
		return overrideColor != null
				? overrideColor
				: Objects.requireNonNull(minecraft.gameRenderer.mainRenderTarget().getColorTextureView());
	}

	public static GpuTextureView depth(Minecraft minecraft) {
		return overrideDepth != null
				? overrideDepth
				: Objects.requireNonNull(minecraft.gameRenderer.mainRenderTarget().getDepthTextureView());
	}
}
