package snownee.spacefold.datagen;

import java.util.concurrent.CompletableFuture;

import net.fabricmc.fabric.api.datagen.v1.FabricPackOutput;
import net.minecraft.core.HolderLookup;
import net.minecraft.core.registries.Registries;
import net.minecraft.resources.ResourceKey;
import net.minecraft.tags.BlockTags;
import net.minecraft.world.level.block.Block;
import snownee.kiwi.BlockObject;
import snownee.kiwi.datagen.KiwiBlockTagsProvider;
import snownee.spacefold.CoreModule;

public class SpaceFoldBlockTags extends KiwiBlockTagsProvider {

	public SpaceFoldBlockTags(FabricPackOutput output, CompletableFuture<HolderLookup.Provider> registryLookupFuture) {
		super(output, registryLookupFuture);
	}

	private static ResourceKey<Block> blockKey(BlockObject<?> block) {
		return ResourceKey.create(Registries.BLOCK, block.key());
	}

	@Override
	protected void addTags(HolderLookup.Provider registries) {
		builder(CoreModule.CHAMBER_WINDOWS).add(blockKey(CoreModule.CHAMBER_WINDOW), blockKey(CoreModule.INTERFACE_WINDOW));

		builder(BlockTags.DRAGON_IMMUNE).add(
				blockKey(CoreModule.CHAMBER_WALL),
				blockKey(CoreModule.CHAMBER_WINDOW),
				blockKey(CoreModule.INTERFACE),
				blockKey(CoreModule.INTERFACE_WINDOW));
		builder(BlockTags.WITHER_IMMUNE).add(
				blockKey(CoreModule.CHAMBER_WALL),
				blockKey(CoreModule.CHAMBER_WINDOW),
				blockKey(CoreModule.INTERFACE),
				blockKey(CoreModule.INTERFACE_WINDOW));

		builder(BlockTags.MINEABLE_WITH_PICKAXE).add(
				blockKey(CoreModule.SIMULATOR),
				blockKey(CoreModule.FACTORY),
				blockKey(CoreModule.REPEATER),
				blockKey(CoreModule.SIMULATION_REDSTONE));
		builder(BlockTags.NEEDS_DIAMOND_TOOL).add(
				blockKey(CoreModule.SIMULATOR),
				blockKey(CoreModule.FACTORY));
		builder(BlockTags.NEEDS_IRON_TOOL).add(
				blockKey(CoreModule.REPEATER));

		builder((BlockTags.DANGEROUS_FOR_TELEPORTATION)).add(blockKey(CoreModule.SIMULATOR));
	}
}
