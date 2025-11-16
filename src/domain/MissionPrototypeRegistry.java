package domain;

import java.util.HashMap;
import java.util.Map;

import models.SpacecraftComponent;

/**
 * Keeps prototype components and returns fresh copies when needed.
 */
public class MissionPrototypeRegistry {
    private final Map<String, SpacecraftComponent> prototypes = new HashMap<>();

    public void register(String key, SpacecraftComponent component) {
        prototypes.put(key, component);
    }

    public SpacecraftComponent createCopy(String key) {
        SpacecraftComponent prototype = prototypes.get(key);
        if (prototype == null) {
            throw new IllegalArgumentException("No prototype registered for key: " + key);
        }
        return prototype.copy();
    }
}
