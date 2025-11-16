package decorator;

import models.SpacecraftComponent;

/**
 * Base decorator that allows augmenting spacecraft components without altering the originals.
 */
public abstract class SpacecraftComponentDecorator implements SpacecraftComponent {
    private final SpacecraftComponent component;

    protected SpacecraftComponentDecorator(SpacecraftComponent component) {
        this.component = component;
    }

    protected SpacecraftComponent component() {
        return component;
    }

    @Override
    public String getDesignation() {
        return component.getDesignation();
    }

    @Override
    public double getMassKg() {
        return component.getMassKg();
    }

    @Override
    public SpacecraftComponent copy() {
        return copyWith(component.copy());
    }

    protected abstract SpacecraftComponent copyWith(SpacecraftComponent componentCopy);

    @Override
    public String toString() {
        return component.toString();
    }
}
