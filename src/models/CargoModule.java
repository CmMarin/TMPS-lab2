package models;

/**
 * Cargo module for transporting supplies or equipment.
 */
public class CargoModule extends AbstractSpacecraftComponent {
    private final double cargoCapacityTons;

    public CargoModule(String designation, double massKg, double cargoCapacityTons) {
        super(designation, massKg);
        this.cargoCapacityTons = cargoCapacityTons;
    }

    public double getCargoCapacityTons() {
        return cargoCapacityTons;
    }

    @Override
    public String toString() {
        return "CargoModule{" + getDesignation() + ", capacity=" + cargoCapacityTons + "t, mass=" + getMassKg() + "kg}";
    }
}
