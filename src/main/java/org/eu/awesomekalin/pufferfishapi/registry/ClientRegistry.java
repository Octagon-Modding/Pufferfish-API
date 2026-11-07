package org.eu.awesomekalin.pufferfishapi.registry;

import net.minecraft.client.gui.screens.MenuScreens;
import net.neoforged.neoforge.client.registries.DeferredClientRegister;
import net.neoforged.neoforge.registries.DeferredHolder;
import org.eu.awesomekalin.pufferfishapi.PufferfishAPI;
import org.eu.awesomekalin.pufferfishapi.menus.ChestMenu;
import org.eu.awesomekalin.pufferfishapi.menus.ChestScreen;
import org.eu.awesomekalin.pufferfishapi.util.ChestSettings;
import org.jetbrains.annotations.NotNull;

public class ClientRegistry {
    private final String modId;
    private final DeferredClientRegister.MenuScreen SCREENS;

    public ClientRegistry(String modId) {
        this.modId = modId;
        SCREENS = new DeferredClientRegister.MenuScreen(modId);
    }

    public DeferredHolder<MenuScreens.ScreenConstructor<?, ?>, MenuScreens.ScreenConstructor<ChestMenu, ChestScreen>> registerChestScreen(ChestSettings chestSettings) {
        return SCREENS.<ChestMenu, ChestScreen>registerScreen(chestSettings.menu.data, (MenuScreens.ScreenConstructor<@NotNull ChestMenu, @NotNull ChestScreen>) (menu1, inv, component) -> new ChestScreen(menu1, inv, chestSettings));
    }

    public void register() {
        SCREENS.register(PufferfishAPI.eventBus);
    }
}
