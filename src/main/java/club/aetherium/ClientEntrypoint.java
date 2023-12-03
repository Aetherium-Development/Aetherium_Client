package club.aetherium;

import club.aetherium.api.util.impl.general.KeyBindingRegistry;
import club.aetherium.api.util.impl.io.Logger;
import club.aetherium.client.AetheriumClient;
import net.fabricmc.api.ClientModInitializer;

public class ClientEntrypoint implements ClientModInitializer {
	@Override	
	public void onInitializeClient() {
		Logger.info("Client Entrypoint Phase");
		KeyBindingRegistry.register(AetheriumClient.modMenu);
	}
}
