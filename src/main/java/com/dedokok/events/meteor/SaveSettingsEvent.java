package com.dedokok.events.meteor;

import com.dedokok.events.Cancellable;

public class SaveSettingsEvent extends Cancellable {
    private static final SaveSettingsEvent INSTANCE = new SaveSettingsEvent();

    public static SaveSettingsEvent get() {
        INSTANCE.setCancelled(false);
        return INSTANCE;
    }
}
