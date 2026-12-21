package com.dedokok.systems.modules.Feature.AutoAnswerer;


import com.dedokok.gui.WidgetScreen;

import java.util.HashMap;
import java.util.Map;

public class AutoAnswerFactory {
    private final Map<String, Factory> factories;
    public WidgetScreen screen = null;

    public AutoAnswerFactory() {
        factories = new HashMap<>();
        factories.put(AutoAnswerBlock.type, AutoAnswerBlock::new);
    }

    public AutoAnswerBlock createInstruction(String name) {
        if (factories.containsKey(name)) return factories.get(name).create();
        return null;
    }

    private interface Factory {
        AutoAnswerBlock create();
    }
}
