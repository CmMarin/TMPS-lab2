package factory;

import models.CargoModule;
import models.CrewModule;
import models.LifeSupportModule;
import models.PropulsionModule;

/**
 * Concrete factory for lunar surface missions.
 */
public class LunarMissionFactory implements SpacecraftFactory {
    @Override
    public String missionProfile() {
        return "Lunar mission";
    }

    @Override
    public CrewModule createCrewModule() {
        return new CrewModule("Crew-Lunar", 8200, 2);
    }

    @Override
    public LifeSupportModule createLifeSupportModule() {
        return new LifeSupportModule("LifeSupport-Lunar", 5400, 14);
    }

    @Override
    public PropulsionModule createPropulsionModule() {
        return new PropulsionModule("Propulsion-Lunar", 6300, 120, "LOX/LH2");
    }

    @Override
    public CargoModule createCargoModule() {
        return new CargoModule("Cargo-Lunar", 4100, 2.5);
    }
}
