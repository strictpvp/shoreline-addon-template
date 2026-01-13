/*
 * Copyright (c) 2026 strictpvp
 * Original source: https://github.com/strictpvp/shoreline-addon-template
 * Licensed under the MIT License.
 */

package me.strictpvp.shorelineAddon.util;

import com.mojang.brigadier.CommandDispatcher;
import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.command.CommandSource;
import net.shoreline.client.api.command.Command;
import net.shoreline.client.api.module.Module;
import net.shoreline.client.api.module.ToggleModule;
import net.shoreline.client.impl.manager.ModuleManager;
import net.shoreline.client.impl.manager.client.CommandManager;
import net.shoreline.client.init.Managers;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Map;

// Don't delete this class
public class FeatureUtils {

    public static void registerModule(Module module) {
        try {
            ModuleManager manager = Managers.MODULE;
            Method register = ModuleManager.class.getDeclaredMethod("register", Module.class);
            register.setAccessible(true);
            register.invoke(manager, module);

            if (module instanceof ToggleModule tModule) {
                Managers.MACRO.register(tModule.getKeybinding());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Sort modules by alphabet
     */
    @SuppressWarnings("unchecked")
    public static void sortModules() {
        try {
            Field field = ModuleManager.class.getDeclaredField("modules");
            field.setAccessible(true);
            Map<String, Module> modules = (Map<String, Module>) field.get(Managers.MODULE);

            List<Map.Entry<String, Module>> entries = new ArrayList<>(modules.entrySet());
            entries.sort(Map.Entry.comparingByKey());
            modules.clear();

            for (Map.Entry<String, Module> e : entries) {
                modules.put(e.getKey(), e.getValue());
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    @SuppressWarnings("unchecked")
    public static void registerCommand(Command command) {
        try {
            // register command
            Method register = CommandManager.class.getDeclaredMethod("register", Command.class);
            register.setAccessible(true);
            register.invoke(Managers.COMMAND, command);

            // register dispatcher
            Field field = CommandManager.class.getDeclaredField("dispatcher");
            field.setAccessible(true);
            CommandDispatcher<CommandSource> dispatcher = (CommandDispatcher<CommandSource>) field.get(Managers.COMMAND);

            for(LiteralArgumentBuilder<CommandSource> builder : command.getCommandBuilders()) {
                command.buildCommand(builder);
                dispatcher.register(builder);
            }
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Sort commands by alphabet
     */
    @SuppressWarnings("unchecked")
    public static void sortCommands() {
        try {
            Field field = CommandManager.class.getDeclaredField("commands");
            field.setAccessible(true);
            List<Command> commands = (List<Command>) field.get(Managers.COMMAND);

            commands.sort(Comparator.comparing(Command::getName));
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
