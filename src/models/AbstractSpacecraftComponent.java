package models;

/**
 * Base class that provides cloning support for spacecraft components.
 */
public abstract class AbstractSpacecraftComponent implements SpacecraftComponent {
    private final String designation;
    private final double massKg;

    protected AbstractSpacecraftComponent(String designation, double massKg) {
        this.designation = designation;
        this.massKg = massKg;
    }

    @Override
    public String getDesignation() {
        return designation;
    }

    @Override
    public double getMassKg() {
        return massKg;
    }

    @Override
    public SpacecraftComponent copy() {
        try {
            return (SpacecraftComponent) this.clone();
        } catch (CloneNotSupportedException e) {
            throw new IllegalStateException("Component cloning failed", e);
        }
    }

    @Override
    protected Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    @Override
    public String toString() {
        return designation + " (" + massKg + "kg)";
    }
}
