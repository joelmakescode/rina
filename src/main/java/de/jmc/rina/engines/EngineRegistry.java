package de.jmc.rina.engines;

import java.util.ArrayList;
import java.util.List;


public class EngineRegistry {
    private final List<Engine> engines = new ArrayList<>();

    public void register(Engine engine) {
        engines.add(engine);
    }

    public void enableAll() {
        engines.forEach(Engine::registerListener);
    }
}
