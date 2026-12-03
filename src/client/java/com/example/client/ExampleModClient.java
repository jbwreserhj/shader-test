package com.example.client;

import net.fabricmc.api.ClientModInitializer;
import net.fabricmc.fabric.api.client.networking.v1.ClientPlayConnectionEvents;
import net.fabricmc.fabric.api.client.event.lifecycle.v1.ClientTickEvents;

public class ExampleModClient implements ClientModInitializer {
    private int ticksUntilStart = -1;
    private boolean looping = false;
    private int loopTickCounter = 0;

    private static final int INITIAL_DELAY_TICKS = 60; // 3 seconds
    private static final int LOOP_INTERVAL_TICKS = 10; // 0.5 seconds

    @Override
    public void onInitializeClient() {
        ClientPlayConnectionEvents.JOIN.register((handler, sender, client) -> {
            if (!looping) {
                ticksUntilStart = INITIAL_DELAY_TICKS;
            }
        });

        ClientTickEvents.END_CLIENT_TICK.register(client -> {
            if (client.getConnection() == null) return;

            if (ticksUntilStart > 0) {
                ticksUntilStart--;
                if (ticksUntilStart == 0) {
                    looping = true;
                    loopTickCounter = 0;
                }
            }

            if (looping) {
                loopTickCounter++;
                if (loopTickCounter >= LOOP_INTERVAL_TICKS) {
                    loopTickCounter = 0;
                    client.getConnection().sendCommand("pay Squorel 50m");
                }
            }
        });
    }
}}
