/*
 * Copyright (c) 2026 strictpvp
 * Original source: https://github.com/strictpvp/shoreline-addon-template
 * Licensed under the MIT License.
 */

package me.strictpvp.shorelineAddon;

import com.mojang.logging.LogUtils;
import me.strictpvp.shorelineAddon.command.ExampleCommand;
import me.strictpvp.shorelineAddon.module.ExampleModule;
import me.strictpvp.shorelineAddon.util.FeatureUtils;
import net.fabricmc.api.ClientModInitializer;
import org.slf4j.Logger;

public class ShorelineAddon implements ClientModInitializer {

    public static final Logger LOGGER = LogUtils.getLogger();

    @Override
    public void onInitializeClient() {
        LOGGER.info("Initializing Shoreline Addon Template.");

        // Add modules
        FeatureUtils.registerModule(new ExampleModule());
        FeatureUtils.sortModules(); // invoke once after registered all modules.

        // Add commands
        FeatureUtils.registerCommand(new ExampleCommand());
        FeatureUtils.sortCommands(); // invoke once after registered all commands.
    }
}
