# Laboratory 2 Report – Structural Design Patterns (Java)

**Clima Marin**  
**Faculty:** FAF-231  
**Course:** TMPS

## 1. Objectives Recap
This lab continues the mission-planning system from Laboratory 1, keeping the creational foundations while introducing **structural design patterns**. Key targets:
- reuse the existing domain and client while enriching it with user-facing features;
- integrate at least three structural patterns that solve real needs in the project;
- preserve the layered structure (client, domain, factory, models, etc.) and keep a single console client entry point.

## 2. Domain and Motivation
**Domain**: Space mission planning for planetary exploration.

Structural patterns address the next set of requirements gathered from operators:
- mission teams wanted one high-level interface instead of juggling planner, registry, and defaults → **Facade**;
- spacecraft configurations should be composable to show logical subsystems → **Composite**;
- optional upgrades (radiation shielding, telemetry) must be stacked dynamically without altering base modules → **Decorator**.

These enhancements complement the creational patterns from Lab 1 and show how structural patterns improve flexibility and maintainability.

## 3. Project Structure and Responsibilities
- `client` – console UI (`client/Main.java`) now interacting solely with the facade.
- `domain` – orchestration services (`MissionOperationsFacade`, `MissionPlanner`, singleton `MissionControl`, `MissionPrototypeRegistry`, request/default DTOs).
- `factory` – mission profile factories reused from Lab 1 (`SpacecraftFactory`, `LunarMissionFactory`, `MarsMissionFactory`).
- `models` – immutable mission data, module classes, plus the new `SpacecraftAssembly` composite.
- `decorator` – decorators that wrap spacecraft components (`SpacecraftComponentDecorator`, `RadiationShieldDecorator`, `TelemetryUpgradeDecorator`).

The codebase still respects responsibility-based packaging while highlighting the structural layer introduced in this iteration.

## 4. Structural Pattern Implementations
### Facade – `domain.MissionOperationsFacade`
- **Purpose**: simplify the client’s interaction with mission planning services.
- **Design**: the facade stores factories, proxies prototype registration/cloning, encapsulates default reads/writes, and delegates mission construction to `MissionPlanner`. Supporting classes (`MissionDefaults`, `MissionRequest`) carry data between layers.
- **Result**: `Main` no longer touches `MissionControl`, `MissionPlanner`, or factories directly, reducing coupling and making future UI changes trivial.

```java
MissionOperationsFacade operations = new MissionOperationsFacade(planner, registry, factories);
MissionPlan missionPlan = operations.planMission(request);
```

### Composite – `models.SpacecraftAssembly`
- **Purpose**: model spacecraft as nested assemblies of components.
- **Design**: `SpacecraftAssembly` implements `SpacecraftComponent`, maintains child components, and clones recursively. Total mass is computed by summing children. `MissionPlan`’s renderer walks the tree to display the hierarchy.
- **Result**: The mission summary now showcases assemblies (e.g., logistics package) and their aggregated mass, enabling richer compositions without touching individual module classes.

```java
SpacecraftAssembly spacecraft = new SpacecraftAssembly(request.getMissionName() + " Spacecraft");
spacecraft.addComponent(logistics);
```

### Decorator – `decorator.*`
- **Purpose**: add optional equipment without subclass proliferation.
- **Design**: `SpacecraftComponentDecorator` delegates core behaviour to the wrapped component. Specialized decorators add mass, metadata, or rename the designation while remaining clone-friendly. `MissionPlanner` applies decorators based on request flags.
- **Result**: Operators toggle shielding and telemetry upgrades at runtime. The decorated output makes the additions visible, and base modules stay unchanged.

```java
if (request.isRadiationShielding()) {
    crewModule = new RadiationShieldDecorator(crewModule, 720, "G3");
}
```

## 5. Creational Patterns Reused
The original creational patterns continue to operate alongside the new structural layer:
- **Singleton** – `MissionControl` remains the single source for mission defaults.
- **Builder** – `MissionPlan` assembles immutable mission objects.
- **Abstract Factory** – profile-specific factories still generate component families.
- **Prototype** – resupply drones are cloned from registered prototypes.

This synergy demonstrates how creational and structural patterns coexist in a cohesive design.

## 6. Interactive Walkthrough
1. **Compile** (PowerShell example):
   ```powershell
   cd g:\TMPS-lab2
   $sources = Get-ChildItem -Recurse -Filter *.java | ForEach-Object { $_.FullName }
   javac -d out $sources
   ```
2. **Run**: `java -cp out client.Main`
3. **Menu actions**:
   - `[1] Set defaults` – updates `MissionControl` through the facade.
   - `[2] Plan a mission` – choose a profile, adjust crew size, decide on drone inclusion, shielding, and telemetry. The output lists composite assemblies with decorator metadata and total mass.
   - `[3] Clone prototype` – verifies the prototype registry still returns distinct clones.
   - `[0] Exit` – terminates the console.

Example output for a Mars mission with shielding enabled:
```
Mission: Hello
Type: Mars mission
Crew: 3
Duration: 42 days
Launch: Standard Launcher
Total Mass: 49420.0 kg
Components:
  - Hello Spacecraft Assembly (49420.0kg)
    - CrewModule{Crew-Mars, capacity=4, mass=12500.0kg} + Shield[G3, +720.0kg]
    - LifeSupport{LifeSupport-Mars, days=180, mass=9400.0kg}
    - Propulsion{Propulsion-Mars, thrust=240.0kN, propellant=Methalox, mass=15800.0kg}
    - Logistics Package Assembly (11000.0kg)
      - CargoModule{Cargo-Mars, capacity=8.2t, mass=9800.0kg}
      - Drone{ResupplyDrone, id=DroneA, mass=1200.0kg}
```

## 7. Requirement Checklist
- ✅ Reused prior project and domain without introducing extra clients.
- ✅ Implemented **Facade**, **Composite**, and **Decorator** with tangible features.
- ✅ Maintained responsibility-based package structure (client, domain, factory, models, decorator).
- ✅ Demonstrated behaviour via the console, highlighting both structural and creational interactions.

## 8. Future Enhancements
- Additional decorators (thermal protection, avionics upgrades) to showcase stacking behaviour.
- New composite assemblies (science payloads, EVA kits) for richer mission plans.
- Potential Proxy/Flyweight extensions around telemetry to further explore structural patterns.

The report documents how the system evolved from a purely creational showcase into a solution that also leverages structural design patterns to deliver more capable mission planning features.
