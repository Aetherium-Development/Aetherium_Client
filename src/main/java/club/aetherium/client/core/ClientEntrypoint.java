package club.aetherium.client.core;

import net.fabricmc.api.ClientModInitializer;

public class ClientEntrypoint implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		Aetherium.INSTANCE.init();
	}
}
