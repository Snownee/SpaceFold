package snownee.spacefold.client;

import java.util.ArrayList;
import java.util.List;

import net.minecraft.client.gui.GuiGraphicsExtractor;
import net.minecraft.client.gui.GuiPipeline;
import net.minecraft.client.gui.components.Tooltip;
import net.minecraft.client.gui.components.inventory.SlotWidget;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.AbstractContainerScreen;
import net.minecraft.network.chat.Component;
import net.minecraft.resources.Identifier;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.Slot;
import net.minecraft.world.item.ItemStack;
import snownee.spacefold.menu.RepeaterMenu;

public class RepeaterScreen extends AbstractContainerScreen<RepeaterMenu> {
	private static final Identifier TEXTURE = Identifier.withDefaultNamespace("textures/gui/container/generic_54.png");

	public RepeaterScreen(RepeaterMenu menu, Inventory inventory, Component title) {
		super(menu, inventory, title, 176, 222);
		this.inventoryLabelY = 128;
	}

	@Override
	public void extractBackground(GuiGraphicsExtractor graphics) {
		super.extractBackground(graphics);
		graphics.blit(GuiPipeline.TEXTURED, TEXTURE, leftPos, topPos, 0.0F, 0.0F, imageWidth, imageHeight, 256, 256);
	}

	@Override
	protected void updateSlotWidgets() {
		List<SlotWidget> widgets = new ArrayList<>(menu.slots.size());
		for (Slot slot : menu.slots) {
			widgets.add(new SlotWidget(slot, minecraft, imageWidth, leftPos, topPos, this::createSlotTooltip));
		}
		setSlotWidgets(widgets);
	}

	private Tooltip createSlotTooltip(Slot slot, ItemStack itemStack) {
		List<Component> lines = new ArrayList<>(Screen.getTooltipFromItem(minecraft, itemStack));
		String key = switch (slot.index) {
			case RepeaterMenu.INPUT_SIGN -> "gui.spacefold.repeater_inputs_tip";
			case RepeaterMenu.OUTPUT_SIGN -> "gui.spacefold.repeater_outputs_tip";
			case RepeaterMenu.MATERIAL_SIGN -> "gui.spacefold.repeater_materials_tip";
			default -> null;
		};
		if (key != null) {
			lines.add(Component.translatable(key));
		}
		return Tooltip.createForItem(lines, itemStack);
	}
}
