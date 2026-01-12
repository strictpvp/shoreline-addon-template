package me.strictpvp.shorelineAddon.command;

import com.mojang.brigadier.builder.LiteralArgumentBuilder;
import net.minecraft.command.CommandSource;
import net.shoreline.client.api.command.Command;
import net.shoreline.client.util.chat.ChatUtil;

public class ExampleCommand extends Command {

    public ExampleCommand() {
        super("Example", "example description", literal("example"));
    }

    @Override
    public void buildCommand(LiteralArgumentBuilder<CommandSource> builder) {
        builder.executes(context -> {
            ChatUtil.clientSendMessage("This is a command example.\nYou can find more examples in (External_Libraries/shoreline/net.shoreline.client.impl.command)");
            return 1;
        });
    }
}
