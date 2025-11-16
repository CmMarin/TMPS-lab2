package decorator;

import models.SpacecraftComponent;

/**
 * Decorator that equips a component with advanced telemetry instrumentation.
 */
public class TelemetryUpgradeDecorator extends SpacecraftComponentDecorator {
    private final double instrumentationMassKg;

    public TelemetryUpgradeDecorator(SpacecraftComponent component, double instrumentationMassKg) {
        super(component);
        this.instrumentationMassKg = instrumentationMassKg;
    }

    @Override
    public double getMassKg() {
        return component().getMassKg() + instrumentationMassKg;
    }

    @Override
    public String getDesignation() {
        return component().getDesignation() + "-TEL";
    }

    @Override
    public SpacecraftComponent copyWith(SpacecraftComponent componentCopy) {
        return new TelemetryUpgradeDecorator(componentCopy, instrumentationMassKg);
    }

    @Override
    public String toString() {
        return component().toString() + " + Telemetry[+" + instrumentationMassKg + "kg]";
    }
}
