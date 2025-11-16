package domain;

import factory.SpacecraftFactory;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import models.MissionPlan;
import models.SpacecraftComponent;

/**
 * Facade that orchestrates the mission planning subsystems for the client.
 */
public class MissionOperationsFacade {
    private final MissionPlanner planner;
    private final MissionPrototypeRegistry registry;
    private final Map<String, SpacecraftFactory> factories;
    private final MissionControl missionControl = MissionControl.getInstance();

    public MissionOperationsFacade(MissionPlanner planner,
            MissionPrototypeRegistry registry,
            Map<String, SpacecraftFactory> factories) {
        this.planner = planner;
        this.registry = registry;
        this.factories = new LinkedHashMap<>(factories);
    }

    public MissionDefaults readDefaults() {
        int duration = missionControl.getIntProperty("defaultDurationDays", 30);
        String launchVehicle = missionControl.getProperty("defaultLaunchVehicle");
        int crew = missionControl.getIntProperty("defaultCrewSize", 3);
        boolean includeDrone = missionControl.getBooleanProperty("defaultIncludeDrone", true);
        return new MissionDefaults(duration, launchVehicle, crew, includeDrone);
    }

    public void updateDefaults(MissionDefaults defaults) {
        missionControl.setProperty("defaultDurationDays", Integer.toString(defaults.getDurationDays()));
        missionControl.setProperty("defaultLaunchVehicle", defaults.getLaunchVehicle());
        missionControl.setProperty("defaultCrewSize", Integer.toString(defaults.getCrewSize()));
        missionControl.setProperty("defaultIncludeDrone", Boolean.toString(defaults.isIncludeDrone()));
    }

    public Map<String, String> availableProfiles() {
        Map<String, String> profiles = new LinkedHashMap<>();
        for (Map.Entry<String, SpacecraftFactory> entry : factories.entrySet()) {
            profiles.put(entry.getKey(), entry.getValue().missionProfile());
        }
        return Collections.unmodifiableMap(profiles);
    }

    public MissionPlan planMission(MissionRequest request) {
        SpacecraftFactory factory = factories.get(request.getProfileKey());
        if (factory == null) {
            throw new IllegalArgumentException("Unknown mission profile key: " + request.getProfileKey());
        }
        return planner.buildMission(request, factory);
    }

    public void registerPrototype(String key, SpacecraftComponent component) {
        registry.register(key, component);
    }

    public SpacecraftComponent clonePrototype(String key) {
        return registry.createCopy(key);
    }
}
