package models;

/**
 * Represents a component that can be installed on a spacecraft. Implements Prototype via copy().
 */
public interface SpacecraftComponent extends Cloneable {
    String getDesignation();

    double getMassKg();

    SpacecraftComponent copy();
}
