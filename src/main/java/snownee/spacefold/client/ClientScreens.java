package snownee.spacefold.client;

import java.util.IdentityHashMap;
import java.util.Map;

import org.jspecify.annotations.Nullable;

import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.client.gui.screens.Screen;
import net.minecraft.client.gui.screens.inventory.MenuAccess;
import net.minecraft.world.entity.player.Inventory;
import net.minecraft.world.inventory.AbstractContainerMenu;
import net.minecraft.world.inventory.MenuType;

public final class ClientScreens {
	private static final Map<MenuType<?>, MenuScreens.ScreenConstructor<?, ?>> SCREENS = new IdentityHashMap<>();

	private ClientScreens() {
	}

	public static <M extends AbstractContainerMenu, U extends Screen & MenuAccess<M>> void register(
			MenuType<M> type,
			MenuScreens.ScreenConstructor<M, U> constructor) {
		SCREENS.put(type, constructor);
	}

	public static MenuScreens.@Nullable ScreenConstructor<?, ?> get(MenuType<?> type) {
		return SCREENS.get(type);
	}
}
