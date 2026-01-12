package me.strictpvp.shorelineAddon.mixin;

import net.minecraft.client.MinecraftClient;
import net.minecraft.client.RunArgs;
import org.spongepowered.asm.mixin.Mixin;
import org.spongepowered.asm.mixin.injection.At;
import org.spongepowered.asm.mixin.injection.Inject;
import org.spongepowered.asm.mixin.injection.callback.CallbackInfo;

@Mixin(MinecraftClient.class)
public class ExampleMixin {

    @Inject(method = "<init>", at = @At("HEAD"))
    private static void onInit(RunArgs args, CallbackInfo ci) {
        System.out.println("Hello, Minecraft!");
    }
}
