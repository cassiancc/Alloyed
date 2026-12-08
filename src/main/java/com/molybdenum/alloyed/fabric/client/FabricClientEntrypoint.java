package com.molybdenum.alloyed.fabric.client;

//? fabric {
import com.molybdenum.alloyed.AlloyedClient;
import com.molybdenum.alloyed.client.screen.ForgeScreen;
import com.molybdenum.alloyed.common.screen.ModMenuTypes;
import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.core.registries.BuiltInClientRegistries;
import net.minecraft.client.gui.screens.MenuScreens;
import net.minecraft.core.WritableRegistry;

public class FabricClientEntrypoint implements ClientModInitializer {
	@Override
	public void onInitializeClient() {
		AlloyedClient.onClientInit();
		AlloyedClient.clientSetup();
		MenuScreens.register((WritableRegistry<MenuScreens.ScreenConstructor<?,?>>) BuiltInClientRegistries.MENU_SCREEN, ModMenuTypes.FORGE_MENU.get(), ForgeScreen::new);
	}
}
//?}