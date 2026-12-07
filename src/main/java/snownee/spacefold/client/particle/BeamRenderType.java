package snownee.spacefold.client.particle;

import com.mojang.renderpearl.api.pipeline.BlendFunction;
import com.mojang.renderpearl.api.pipeline.ColorTargetState;
import com.mojang.renderpearl.api.pipeline.DepthStencilState;
import com.mojang.renderpearl.api.pipeline.PrimitiveTopology;
import com.mojang.renderpearl.api.pipeline.RenderPipeline;
import com.mojang.renderpearl.api.pipeline.CompareOp;
import com.mojang.blaze3d.vertex.DefaultVertexFormat;

import net.minecraft.client.renderer.RenderPipelines;
import net.minecraft.client.renderer.oit.OitPipelineSet;
import net.minecraft.client.renderer.rendertype.RenderSetup;
import net.minecraft.client.renderer.rendertype.RenderType;

public final class BeamRenderType {
	private static final RenderPipeline PIPELINE = RenderPipelines.register(
			RenderPipeline.builder(RenderPipelines.MATRICES_FOG_SNIPPET)
					.withVertexShader("core/position_color")
					.withFragmentShader("core/position_color")
					.withColorTargetState(new ColorTargetState(BlendFunction.TRANSLUCENT))
					.withVertexBinding(0, DefaultVertexFormat.POSITION_COLOR)
					.withPrimitiveTopology(PrimitiveTopology.TRIANGLES)
					.withCull(false)
					.withDepthStencilState(new DepthStencilState(CompareOp.GREATER_THAN_OR_EQUAL, false))
					.withLocation("pipeline/spacefold_beam")
					.build());

	private static final OitPipelineSet OIT_PIPELINES = RenderPipelines.register(
			OitPipelineSet.builder(
							"spacefold_beam",
							RenderPipeline.builder(RenderPipelines.OIT_DEBUG_FILLED_SNIPPET)
									.withVertexBinding(0, DefaultVertexFormat.POSITION_COLOR)
									.withPrimitiveTopology(PrimitiveTopology.TRIANGLES))
					.build());

	public static final RenderType TYPE = RenderType.create(
			"spacefold_beam",
			RenderSetup.builder(PIPELINE).setOitPipelines(OIT_PIPELINES).createRenderSetup());

	private BeamRenderType() {
	}

	public static void bootstrap() {
	}
}
