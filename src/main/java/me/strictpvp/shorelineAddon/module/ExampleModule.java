package me.strictpvp.shorelineAddon.module;

import net.shoreline.client.api.module.ModuleCategory;
import net.shoreline.client.api.module.ToggleModule;
import net.shoreline.client.impl.event.network.PlayerUpdateEvent;
import net.shoreline.eventbus.annotation.EventListener;

public class ExampleModule extends ToggleModule {

    public ExampleModule() {
        super("ExampleModule", "example description", ModuleCategory.CLIENT);
    }

    @Override
    protected void onEnable() {
        sendModuleMessage("Hello, Shoreline!");
    }

    @EventListener
    private void onUpdate(PlayerUpdateEvent event) {
        // PlayerTickEvent listener example
    }
}
