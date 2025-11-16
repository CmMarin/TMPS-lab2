package models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * MissionPlan uses the Builder pattern to assemble immutable mission definitions.
 */
public final class MissionPlan {
    private final String missionName;
    private final String missionType;
    private final int crewSize;
    private final int durationDays;
    private final String launchVehicle;
    private final List<SpacecraftComponent> components;

    private MissionPlan(Builder builder) {
        this.missionName = builder.missionName;
        this.missionType = builder.missionType;
        this.crewSize = builder.crewSize;
        this.durationDays = builder.durationDays;
        this.launchVehicle = builder.launchVehicle;
        this.components = Collections.unmodifiableList(new ArrayList<>(builder.components));
    }

    public String getMissionName() {
        return missionName;
    }

    public String getMissionType() {
        return missionType;
    }

    public int getCrewSize() {
        return crewSize;
    }

    public int getDurationDays() {
        return durationDays;
    }

    public String getLaunchVehicle() {
        return launchVehicle;
    }

    public List<SpacecraftComponent> getComponents() {
        return components;
    }

    @Override
    public String toString() {
        StringBuilder builder = new StringBuilder();
        builder.append("Mission: ").append(missionName).append('\n');
        builder.append("Type: ").append(missionType).append('\n');
        builder.append("Crew: ").append(crewSize).append('\n');
        builder.append("Duration: ").append(durationDays).append(" days").append('\n');
        builder.append("Launch: ").append(launchVehicle).append('\n');
        builder.append("Total Mass: ").append(String.format("%.1f", getTotalMassKg())).append(" kg").append('\n');
        builder.append("Components:");
        for (SpacecraftComponent component : components) {
            renderComponent(component, "  ", builder);
        }
        return builder.toString();
    }

    public double getTotalMassKg() {
        double sum = 0.0d;
        for (SpacecraftComponent component : components) {
            sum += component.getMassKg();
        }
        return sum;
    }

    private void renderComponent(SpacecraftComponent component, String indent, StringBuilder builder) {
        builder.append('\n').append(indent).append("- ").append(component);
        if (component instanceof SpacecraftAssembly assembly) {
            for (SpacecraftComponent child : assembly.getComponents()) {
                renderComponent(child, indent + "  ", builder);
            }
        }
    }

    public static Builder builder(String missionName) {
        return new Builder(missionName);
    }

    public static final class Builder {
        private final String missionName;
    private String missionType = "General";
        private int crewSize;
        private int durationDays;
    private String launchVehicle = "Standard";
        private final List<SpacecraftComponent> components = new ArrayList<>();

        private Builder(String missionName) {
            this.missionName = missionName;
        }

        public Builder missionType(String missionType) {
            this.missionType = missionType;
            return this;
        }

        public Builder crewSize(int crewSize) {
            this.crewSize = crewSize;
            return this;
        }

        public Builder durationDays(int durationDays) {
            this.durationDays = durationDays;
            return this;
        }

        public Builder launchVehicle(String launchVehicle) {
            this.launchVehicle = launchVehicle;
            return this;
        }

        public Builder addComponent(SpacecraftComponent component) {
            components.add(component);
            return this;
        }

        public MissionPlan build() {
            if (components.isEmpty()) {
                throw new IllegalStateException("Mission plan requires at least one component");
            }
            return new MissionPlan(this);
        }
    }
}
