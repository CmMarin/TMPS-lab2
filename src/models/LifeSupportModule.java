package models;

/**
 * Life support module reporting how many days of autonomy it provides for the crew.
 */
public class LifeSupportModule extends AbstractSpacecraftComponent {
    private final int autonomyDays;

    public LifeSupportModule(String designation, double massKg, int autonomyDays) {
        super(designation, massKg);
        this.autonomyDays = autonomyDays;
    }

    public int getAutonomyDays() {
        return autonomyDays;
    }

    @Override
    public String toString() {
        return "LifeSupport{" + getDesignation() + ", days=" + autonomyDays + ", mass=" + getMassKg() + "kg}";
    }
}
