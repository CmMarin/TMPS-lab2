package models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Composite component representing an assembly made up of smaller spacecraft components.
 */
public class SpacecraftAssembly implements SpacecraftComponent {
    private final String designation;
    private final List<SpacecraftComponent> components = new ArrayList<>();

    public SpacecraftAssembly(String designation) {
        this.designation = designation;
    }

    public void addComponent(SpacecraftComponent component) {
        components.add(component);
    }

    public boolean isEmpty() {
        return components.isEmpty();
    }

    public List<SpacecraftComponent> getComponents() {
        return Collections.unmodifiableList(components);
    }

    @Override
    public String getDesignation() {
        return designation;
    }

    @Override
    public double getMassKg() {
        double sum = 0.0d;
        for (SpacecraftComponent component : components) {
            sum += component.getMassKg();
        }
        return sum;
    }

    @Override
    public SpacecraftComponent copy() {
        SpacecraftAssembly copy = new SpacecraftAssembly(designation);
        for (SpacecraftComponent component : components) {
            copy.addComponent(component.copy());
        }
        return copy;
    }

    @Override
    public String toString() {
        return designation + " Assembly (" + getMassKg() + "kg)";
    }
}
