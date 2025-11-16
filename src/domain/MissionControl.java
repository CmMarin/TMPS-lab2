package domain;

import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/**
 * Singleton that stores simple mission defaults shared across the app.
 */
public final class MissionControl {
    private static final MissionControl INSTANCE = new MissionControl();
    private final Map<String, String> configuration = new ConcurrentHashMap<>();

    private MissionControl() {
        configuration.put("defaultDurationDays", "30");
    configuration.put("defaultLaunchVehicle", "Standard Launcher");
        configuration.put("defaultCrewSize", "3");
        configuration.put("defaultIncludeDrone", "true");
    }

    public static MissionControl getInstance() {
        return INSTANCE;
    }

    public void setProperty(String key, String value) {
        configuration.put(key, value);
    }

    public String getProperty(String key) {
        return configuration.get(key);
    }

    public int getIntProperty(String key, int fallback) {
        String value = configuration.get(key);
        if (value == null) {
            return fallback;
        }
        try {
            return Integer.parseInt(value);
        } catch (NumberFormatException ex) {
            return fallback;
        }
    }

    public boolean getBooleanProperty(String key, boolean fallback) {
        String value = configuration.get(key);
        if (value == null) {
            return fallback;
        }
        if ("true".equalsIgnoreCase(value)) {
            return true;
        }
        if ("false".equalsIgnoreCase(value)) {
            return false;
        }
        return fallback;
    }
}
