package snownee.spacefold.mixin.client;

import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

import net.minecraft.client.core.registries.ClientRegistries;
import net.minecraft.client.renderer.blockentity.BlockEntityRendererProvider;
import net.minecraft.client.renderer.blockentity.BlockEntityRenderers;
import net.minecraft.client.renderer.blockentity.state.BlockEntityRenderState;
import net.minecraft.core.Registry;
import net.minecraft.core.WritableRegistry;
import net.minecraft.resources.Identifier;
import net.minecraft.resources.ResourceKey;
import net.minecraft.world.level.block.entity.BlockEntity;
import snownee.spacefold.SpaceFold;
import snownee.spacefold.block.entity.FactoryBlockEntity;
import snownee.spacefold.client.FactoryRenderer;
import snownee.spacefold.client.FactoryRenderState;

@Mixin(BlockEntityRenderers.class)
public class BlockEntityRenderersMixin {
	@Inject(method = "bootstrap", at = @At("TAIL"))
	private static void spacefold$bootstrap(
			WritableRegistry<BlockEntityRendererProvider<?, ?>> registry,
			CallbackInfo ci) {
		register(registry, SpaceFold.id("factory"), (BlockEntityRendererProvider<FactoryBlockEntity, FactoryRenderState>) FactoryRenderer::new);
	}

	private static <T extends BlockEntity, S extends BlockEntityRenderState> void register(
			WritableRegistry<BlockEntityRendererProvider<?, ?>> registry,
			Identifier id,
			BlockEntityRendererProvider<T, S> provider) {
		Registry.register(registry, ResourceKey.create(ClientRegistries.BLOCK_ENTITY_RENDERER, id), provider);
	}
}
