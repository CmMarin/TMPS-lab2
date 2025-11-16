package domain;

import decorator.RadiationShieldDecorator;
import decorator.TelemetryUpgradeDecorator;
import factory.SpacecraftFactory;
import models.MissionPlan;
import models.SpacecraftAssembly;
import models.SpacecraftComponent;

/**
 * Builds mission plans using the configured factories and stored defaults.
 */
public class MissionPlanner {
    private final MissionPrototypeRegistry prototypeRegistry;
    private final MissionControl missionControl = MissionControl.getInstance();

    public MissionPlanner(MissionPrototypeRegistry prototypeRegistry) {
        this.prototypeRegistry = prototypeRegistry;
    }

    public MissionPlan buildMission(MissionRequest request, SpacecraftFactory factory) {
        MissionPlan.Builder builder = MissionPlan.builder(request.getMissionName())
            .missionType(factory.missionProfile())
            .crewSize(request.getCrewSize())
            .durationDays(missionControl.getIntProperty("defaultDurationDays", 30))
            .launchVehicle(missionControl.getProperty("defaultLaunchVehicle"));

        SpacecraftAssembly spacecraft = new SpacecraftAssembly(request.getMissionName() + " Spacecraft");

        SpacecraftComponent crewModule = factory.createCrewModule();
        if (request.isRadiationShielding()) {
            crewModule = new RadiationShieldDecorator(crewModule, 720, "G3");
        }

        SpacecraftComponent lifeSupport = factory.createLifeSupportModule();

        SpacecraftComponent propulsion = factory.createPropulsionModule();
        if (request.isTelemetryUpgrade()) {
            propulsion = new TelemetryUpgradeDecorator(propulsion, 95);
        }

        spacecraft.addComponent(crewModule);
        spacecraft.addComponent(lifeSupport);
        spacecraft.addComponent(propulsion);

        SpacecraftAssembly logistics = new SpacecraftAssembly("Logistics Package");
        SpacecraftComponent cargoModule = factory.createCargoModule();
        logistics.addComponent(cargoModule);

        if (request.isIncludeDrone()) {
            SpacecraftComponent drone = prototypeRegistry.createCopy("resupply-drone");
            logistics.addComponent(drone);
        }

        if (!logistics.isEmpty()) {
            spacecraft.addComponent(logistics);
        }

        builder.addComponent(spacecraft);
        return builder.build();
    }
}
