package snownee.spacefold.client.particle;

import java.util.Locale;
import java.util.function.Function;

import com.mojang.blaze3d.pipeline.RenderPipeline;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;
import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;

import net.minecraft.client.renderer.oit.OitStage;
import net.minecraft.client.renderer.pipeline.RenderPipelines;
import net.minecraft.client.renderer.rendertype.LayeringTransform;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;

public final class CubeRenderType {
	private static final Function<OitStage, RenderPipeline> PIPELINES = stage -> {
		RenderPipeline.Builder builder = RenderPipeline.builder(RenderPipelines.MATRICES_FOG_SNIPPET)
				.withVertexShader("core/position_color")
				.withFragmentShader("core/position_color")
				.withVertexBinding(0, DefaultVertexFormat.POSITION_COLOR)
				.withPrimitiveTopology(PrimitiveTopology.QUADS)
				.withCull(true);
		if (stage == null) {
			builder.withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
					.withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, true))
					.withLocation("pipeline/spacefold_cube");
		} else {
			builder.withSnippet(switch (stage) {
				case DEPTH_BOUNDS -> RenderPipelines.OIT_DEPTH_BOUNDS_SNIPPET;
				case TRANSMITTANCE -> RenderPipelines.OIT_TRANSMITTANCE_SNIPPET;
				case ACCUMULATE -> RenderPipelines.OIT_ACCUMULATE_SNIPPET;
			})
					.withLocation("pipeline/oit_" + stage.name().toLowerCase(Locale.ROOT) + "_spacefold_cube");
		}
		return builder.build();
	};

	public static final RenderType TYPE = RenderType.create(
			"spacefold_cube",
			RenderSetup.builder(PIPELINES)
					.setLayeringTransform(LayeringTransform.VIEW_OFFSET_Z_LAYERING)
					.createRenderSetup());

	private CubeRenderType() {
	}

	public static void bootstrap() {
	}
}
