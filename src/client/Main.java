package client;

import domain.MissionDefaults;
import domain.MissionOperationsFacade;
import domain.MissionPlanner;
import domain.MissionPrototypeRegistry;
import domain.MissionRequest;
import factory.LunarMissionFactory;
import factory.MarsMissionFactory;
import factory.SpacecraftFactory;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import models.MissionPlan;
import models.ResupplyDrone;
import models.SpacecraftComponent;

/**
 * Console client that lets a user try out the creational patterns in this lab.
 */
public final class Main {
    private Main() {
    }

    private static final Scanner SCANNER = new Scanner(System.in);

    public static void main(String[] args) {
        MissionPrototypeRegistry registry = new MissionPrototypeRegistry();
        MissionPlanner planner = new MissionPlanner(registry);
        Map<String, SpacecraftFactory> factories = new LinkedHashMap<>();
        factories.put("lunar", new LunarMissionFactory());
        factories.put("mars", new MarsMissionFactory());
        MissionOperationsFacade operations = new MissionOperationsFacade(planner, registry, factories);
        operations.updateDefaults(new MissionDefaults(42, "Standard Launcher", 3, true));
        operations.registerPrototype("resupply-drone", new ResupplyDrone("ResupplyDrone", 1200, "DroneA"));

        System.out.println("=== Mission Planner ===");
        boolean running = true;
        while (running) {
            System.out.println();
            System.out.println("[1] Set defaults");
            System.out.println("[2] Plan a mission");
            System.out.println("[3] Clone prototype");
            System.out.println("[0] Exit");
            System.out.print("Select option: ");
            String choice = SCANNER.nextLine().trim();
            switch (choice) {
                case "1":
                    configureDefaults(operations);
                    break;
                case "2":
                    planMission(operations);
                    break;
                case "3":
                    runPrototypeCheck(operations);
                    break;
                case "0":
                    running = false;
                    break;
                default:
                    System.out.println("Unknown option, try again.");
            }
        }

        System.out.println("Mission Planning Console terminated.");
    }

    private static void configureDefaults(MissionOperationsFacade operations) {
        System.out.println();
        System.out.println("-- Configure Defaults --");
        MissionDefaults defaults = operations.readDefaults();
        int duration = readIntWithDefault(
            "Default mission duration (days)",
            1,
            1000,
            defaults.getDurationDays());
        String launchVehicle = readStringWithDefault(
            "Default launch vehicle",
            defaults.getLaunchVehicle());
        int crewSize = readIntWithDefault(
            "Default crew size",
            1,
            10,
            defaults.getCrewSize());
        boolean includeDrone = askYesNoWithDefault(
            "Include resupply drone by default? (y/n)",
            defaults.isIncludeDrone());

        operations.updateDefaults(new MissionDefaults(duration, launchVehicle, crewSize, includeDrone));
        System.out.println("Defaults updated.");
    }

    private static void planMission(MissionOperationsFacade operations) {
        System.out.println();
        System.out.println("-- Plan Mission --");
        System.out.print("Mission name: ");
        String missionName = SCANNER.nextLine().trim();
        if (missionName.isEmpty()) {
            missionName = "Planned Mission";
        }

        String profileKey = selectProfileKey(operations);
        MissionDefaults defaults = operations.readDefaults();
        int crewSize = readIntWithDefault(
            "Crew size",
            1,
            10,
            defaults.getCrewSize());
        boolean includeDrone = askYesNoWithDefault(
            "Include resupply drone prototype? (y/n)",
            defaults.isIncludeDrone());

        boolean defaultShielding = "mars".equals(profileKey);
        boolean radiationShielding = askYesNoWithDefault(
            "Add radiation shielding to crew module? (y/n)",
            defaultShielding);
        boolean telemetryUpgrade = askYesNoWithDefault(
            "Add telemetry upgrade to propulsion? (y/n)",
            false);

        MissionRequest request = new MissionRequest(
            missionName,
            profileKey,
            crewSize,
            includeDrone,
            radiationShielding,
            telemetryUpgrade);

        MissionPlan missionPlan = operations.planMission(request);

        System.out.println();
        System.out.println("Plan created:");
        System.out.println(missionPlan);
    }

    private static String selectProfileKey(MissionOperationsFacade operations) {
        Map<String, String> profiles = operations.availableProfiles();
        List<String> keys = new ArrayList<>(profiles.keySet());
        while (true) {
            System.out.println("Choose mission profile:");
            for (int i = 0; i < keys.size(); i++) {
                String key = keys.get(i);
                System.out.println("  [" + (i + 1) + "] " + profiles.get(key) + " (" + key + ")");
            }
            System.out.print("Selection: ");
            String choice = SCANNER.nextLine().trim();
            if (profiles.containsKey(choice)) {
                return choice;
            }
            try {
                int index = Integer.parseInt(choice) - 1;
                if (index >= 0 && index < keys.size()) {
                    return keys.get(index);
                }
            } catch (NumberFormatException ignored) {
            }
            System.out.println("Invalid choice. Try again.");
        }
    }

    private static void runPrototypeCheck(MissionOperationsFacade operations) {
        System.out.println();
        System.out.println("-- Prototype Clone --");
        SpacecraftComponent first = operations.clonePrototype("resupply-drone");
        SpacecraftComponent second = operations.clonePrototype("resupply-drone");
        System.out.println("First copy:  " + first);
        System.out.println("Second copy: " + second);
        System.out.println("Different objects: " + (first != second));
    }

    private static int readIntWithDefault(String prompt, int min, int max, int defaultValue) {
        while (true) {
            System.out.print(prompt + " [" + defaultValue + "]: ");
            String line = SCANNER.nextLine().trim();
            if (line.isEmpty()) {
                return defaultValue;
            }
            try {
                int value = Integer.parseInt(line);
                if (value < min || value > max) {
                    System.out.println("Value must be between " + min + " and " + max + ".");
                } else {
                    return value;
                }
            } catch (NumberFormatException ex) {
                System.out.println("Enter a whole number.");
            }
        }
    }

    private static boolean askYesNoWithDefault(String prompt, boolean defaultValue) {
        String defaultIndicator = defaultValue ? "Y" : "N";
        while (true) {
            System.out.print(prompt + " [" + defaultIndicator + "]: ");
            String input = SCANNER.nextLine().trim().toLowerCase();
            if (input.isEmpty()) {
                return defaultValue;
            }
            if ("y".equals(input) || "yes".equals(input)) {
                return true;
            }
            if ("n".equals(input) || "no".equals(input)) {
                return false;
            }
            System.out.println("Reply with 'y' or 'n'.");
        }
    }

    private static String readStringWithDefault(String prompt, String defaultValue) {
        System.out.print(prompt + " [" + defaultValue + "]: ");
        String value = SCANNER.nextLine().trim();
        if (value.isEmpty()) {
            return defaultValue;
        }
        return value;
    }
}
