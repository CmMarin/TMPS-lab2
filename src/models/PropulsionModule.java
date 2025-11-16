package models;

/**
 * Propulsion module defining thrust and propellant type.
 */
public class PropulsionModule extends AbstractSpacecraftComponent {
    private final double thrustKn;
    private final String propellant;

    public PropulsionModule(String designation, double massKg, double thrustKn, String propellant) {
        super(designation, massKg);
        this.thrustKn = thrustKn;
        this.propellant = propellant;
    }

    public double getThrustKn() {
        return thrustKn;
    }

    public String getPropellant() {
        return propellant;
    }

    @Override
    public String toString() {
        return "Propulsion{" + getDesignation() + ", thrust=" + thrustKn + "kN, propellant=" + propellant + ", mass=" + getMassKg() + "kg}";
    }
}
