package decorator;

import models.SpacecraftComponent;

/**
 * Adds radiation shielding mass and metadata to a component.
 */
public class RadiationShieldDecorator extends SpacecraftComponentDecorator {
    private final double extraMassKg;
    private final String shieldGrade;

    public RadiationShieldDecorator(SpacecraftComponent component, double extraMassKg, String shieldGrade) {
        super(component);
        this.extraMassKg = extraMassKg;
        this.shieldGrade = shieldGrade;
    }

    @Override
    public double getMassKg() {
        return component().getMassKg() + extraMassKg;
    }

    @Override
    public SpacecraftComponent copyWith(SpacecraftComponent componentCopy) {
        return new RadiationShieldDecorator(componentCopy, extraMassKg, shieldGrade);
    }

    @Override
    public String toString() {
        return component().toString() + " + Shield[" + shieldGrade + ", +" + extraMassKg + "kg]";
    }
}
