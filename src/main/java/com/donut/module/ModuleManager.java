package com.donut.module;

import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;

public final class ModuleManager {
	private static final List<Module> MODULES = new ArrayList<>();

	private ModuleManager() {}

	public static void init() {
		MODULES.add(new StorageFinder());
		MODULES.add(new SpawnerFinder());
	}

	public static List<Module> all() {
		return MODULES;
	}

	public static void tick(Minecraft mc) {
		for (Module m : MODULES) m.onTick(mc);
	}

	public static int activeCount() {
		int n = 0;
		for (Module m : MODULES) if (m.enabled) n++;
		return n;
	}
}
