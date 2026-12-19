package com.donut.module;

import com.donut.setting.Setting;
import java.util.ArrayList;
import java.util.List;
import net.minecraft.client.Minecraft;

public abstract class Module {
	public final String id, name, description, category, icon;
	public boolean enabled, favorite;
	public final List<Setting> settings = new ArrayList<>();

	protected Module(String id, String name, String description, String category, String icon) {
		this.id = id;
		this.name = name;
		this.description = description;
		this.category = category;
		this.icon = icon;
	}

	protected <T extends Setting> T add(T setting) {
		settings.add(setting);
		return setting;
	}

	public void toggle() {
		enabled = !enabled;
		if (!enabled) onDisable();
	}

	public void onTick(Minecraft mc) {}

	public void onDisable() {}
}
