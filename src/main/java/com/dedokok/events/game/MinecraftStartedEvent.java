/*
 * This file is part of the Meteor Client distribution (https://github.com/MeteorDevelopment/meteor-client).
 * Copyright (c) Meteor Development.
 */

package com.dedokok.events.game;

public class MinecraftStartedEvent {
    private static final MinecraftStartedEvent INSTANCE = new MinecraftStartedEvent();

    public static MinecraftStartedEvent get() {
        return INSTANCE;
    }
}
