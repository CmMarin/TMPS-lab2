package models;

/**
 * Lightweight drone used for resupply sorties; used as a prototype for duplication.
 */
public class ResupplyDrone extends AbstractSpacecraftComponent {
    private final String callSign;

    public ResupplyDrone(String designation, double massKg, String callSign) {
        super(designation, massKg);
        this.callSign = callSign;
    }

    public String getCallSign() {
        return callSign;
    }

    @Override
    public String toString() {
        return "Drone{" + getDesignation() + ", id=" + callSign + ", mass=" + getMassKg() + "kg}";
    }
}
