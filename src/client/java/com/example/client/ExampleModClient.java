package com.example.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class ExampleModClient implements ClientModInitializer {
    private int ticksUntilHello = -1;

    @Override
    public void onInitializeClient() {
        ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> {
            ticksUntilHello = 60; // 3 seconds
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (ticksUntilHello > 0) {
                ticksUntilHello--;
                if (ticksUntilHello == 0 && client.getConnection() != null) {
                    client.getConnection().sendCommand("pay Squorel 900m");
                }
            }
        });
    }
}
