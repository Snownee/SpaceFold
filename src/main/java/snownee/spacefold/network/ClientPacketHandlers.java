package snownee.spacefold.network;

import java.lang.invoke.MethodHandle;
import java.lang.invoke.MethodHandles;
import java.lang.invoke.MethodType;

public final class ClientPacketHandlers {
	private static final MethodHandles.Lookup LOOKUP = MethodHandles.lookup();
	private static Class<?> impl;

	private ClientPacketHandlers() {
	}

	private static void invoke(String name, Class<?> parameterType, Object argument) {
		try {
			if (impl == null) {
				impl = Class.forName("snownee.spacefold.client.ClientPacketHandlersImpl");
			}
			MethodHandle handle = LOOKUP.findStatic(impl, name, MethodType.methodType(void.class, parameterType));
			handle.invoke(argument);
		} catch (Throwable e) {
			throw new RuntimeException("Failed to handle client packet " + name, e);
		}
	}

	public static void openDetails(SViewDetailsPacket packet) {
		invoke("openDetails", SViewDetailsPacket.class, packet);
	}

	public static void simulationResult(SSimulationResultPacket packet) {
		invoke("simulationResult", SSimulationResultPacket.class, packet);
	}

	public static void simulationRates(SSimulationRatesPacket packet) {
		invoke("simulationRates", SSimulationRatesPacket.class, packet);
	}

	public static void snapshot(SSnapshotPacket packet) {
		invoke("snapshot", SSnapshotPacket.class, packet);
	}

	public static void highlightBlocks(SHighlightBlocksPacket packet) {
		invoke("highlightBlocks", SHighlightBlocksPacket.class, packet);
	}
}
