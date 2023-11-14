package club.aetherium.client.core;

import club.aetherium.api.event.EventManager;
import net.fabricmc.api.ModInitializer;

public class Mod implements ModInitializer {
	@Override
	public void onInitialize() {
		EventManager.getPubSub().subscribe(new Aetherium());
	}
}
