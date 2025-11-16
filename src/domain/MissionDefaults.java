package domain;

/**
 * Simple data carrier for mission defaults stored in {@link MissionControl}.
 */
public class MissionDefaults {
    private final int durationDays;
    private final String launchVehicle;
    private final int crewSize;
    private final boolean includeDrone;

    public MissionDefaults(int durationDays, String launchVehicle, int crewSize, boolean includeDrone) {
        this.durationDays = durationDays;
        this.launchVehicle = launchVehicle;
        this.crewSize = crewSize;
        this.includeDrone = includeDrone;
    }

    public int getDurationDays() {
        return durationDays;
    }

    public String getLaunchVehicle() {
        return launchVehicle;
    }

    public int getCrewSize() {
        return crewSize;
    }

    public boolean isIncludeDrone() {
        return includeDrone;
    }
}
