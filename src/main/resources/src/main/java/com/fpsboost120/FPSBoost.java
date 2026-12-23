package com.fpsboost120;

import net.fabricmc.api.ClientModInitializer;
import net.minecraft.client.MinecraftClient;

public class FPSBoost implements ClientModInitializer {

    @Override
    public void onInitializeClient() {
        MinecraftClient client = MinecraftClient.getInstance();
        System.out.println("FPS Boost 120 loaded!");
    }
}
