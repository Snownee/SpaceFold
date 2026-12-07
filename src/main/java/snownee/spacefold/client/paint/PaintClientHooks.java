package snownee.spacefold.client.paint;

import java.util.Objects;

import net.minecraft.client.Minecraft;
import net.minecraft.core.BlockPos;

public final class PaintClientHooks {
	private PaintClientHooks() {
	}

	public static void markDirty(BlockPos pos) {
		Objects.requireNonNull(Minecraft.getInstance().level).setSectionDirtyWithNeighbors(pos.getX() >> 4, pos.getY() >> 4, pos.getZ() >> 4);
	}

	public static void markSectionDirty(int sectionX, int sectionY, int sectionZ) {
		Objects.requireNonNull(Minecraft.getInstance().level).setSectionDirtyWithNeighbors(sectionX, sectionY, sectionZ);
	}

	public static void markAllDirty() {
		Minecraft minecraft = Minecraft.getInstance(); minecraft.levelRenderer.invalidateCompiledGeometry(Objects.requireNonNull(minecraft.level), minecraft.options, minecraft.gameRenderer.mainCamera(), minecraft.getBlockColors());
	}
}
