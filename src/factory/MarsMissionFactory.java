package factory;

import models.CargoModule;
import models.CrewModule;
import models.LifeSupportModule;
import models.PropulsionModule;

/**
 * Concrete factory for Mars transfer missions.
 */
public class MarsMissionFactory implements SpacecraftFactory {
    @Override
    public String missionProfile() {
        return "Mars mission";
    }

    @Override
    public CrewModule createCrewModule() {
        return new CrewModule("Crew-Mars", 12500, 4);
    }

    @Override
    public LifeSupportModule createLifeSupportModule() {
        return new LifeSupportModule("LifeSupport-Mars", 9400, 180);
    }

    @Override
    public PropulsionModule createPropulsionModule() {
        return new PropulsionModule("Propulsion-Mars", 15800, 240, "Methalox");
    }

    @Override
    public CargoModule createCargoModule() {
        return new CargoModule("Cargo-Mars", 9800, 8.2);
    }
}
