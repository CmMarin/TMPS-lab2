package factory;

import models.CargoModule;
import models.CrewModule;
import models.LifeSupportModule;
import models.PropulsionModule;

/**
 * Abstract Factory that encapsulates families of spacecraft components per mission profile.
 */
public interface SpacecraftFactory {
    String missionProfile();

    CrewModule createCrewModule();

    LifeSupportModule createLifeSupportModule();

    PropulsionModule createPropulsionModule();

    CargoModule createCargoModule();
}
