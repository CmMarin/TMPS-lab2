package models;

/**
 * Represents a crew module tailored to a specific mission.
 */
public class CrewModule extends AbstractSpacecraftComponent {
    private final int crewCapacity;

    public CrewModule(String designation, double massKg, int crewCapacity) {
        super(designation, massKg);
        this.crewCapacity = crewCapacity;
    }

    public int getCrewCapacity() {
        return crewCapacity;
    }

    @Override
    public String toString() {
        return "CrewModule{" + getDesignation() + ", capacity=" + crewCapacity + ", mass=" + getMassKg() + "kg}";
    }
}
