package domain;

/**
 * Aggregates all inputs required to assemble a mission plan.
 */
public class MissionRequest {
    private final String missionName;
    private final String profileKey;
    private final int crewSize;
    private final boolean includeDrone;
    private final boolean radiationShielding;
    private final boolean telemetryUpgrade;

    public MissionRequest(String missionName,
            String profileKey,
            int crewSize,
            boolean includeDrone,
            boolean radiationShielding,
            boolean telemetryUpgrade) {
        this.missionName = missionName;
        this.profileKey = profileKey;
        this.crewSize = crewSize;
        this.includeDrone = includeDrone;
        this.radiationShielding = radiationShielding;
        this.telemetryUpgrade = telemetryUpgrade;
    }

    public String getMissionName() {
        return missionName;
    }

    public String getProfileKey() {
        return profileKey;
    }

    public int getCrewSize() {
        return crewSize;
    }

    public boolean isIncludeDrone() {
        return includeDrone;
    }

    public boolean isRadiationShielding() {
        return radiationShielding;
    }

    public boolean isTelemetryUpgrade() {
        return telemetryUpgrade;
    }
}
