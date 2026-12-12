import java.util.*;

public class Main {
    public static void main(String[] args) {

        System.out.println("================================================");
        System.out.println("          SPACE MISSION MANAGEMENT SYSTEM");
        System.out.println("================================================");

        // ARRAYLIST - Store Astronaut Names
        ArrayList<String> astronauts = new ArrayList<>();
        astronauts.add("Aarav");
        astronauts.add("Priya");
        astronauts.add("Arjun");
        astronauts.add("Meera");

        System.out.println("\n--- ASTRONAUT DETAILS ---");
        for (String name : astronauts) {
            System.out.println("Astronaut Name: " + name);
        }

        // HASHMAP - Store Mission Details
        HashMap<Integer, String> missions = new HashMap<>();
        missions.put(101, "Mars Exploration");
        missions.put(102, "Moon Research");
        missions.put(103, "Jupiter Observation");

        System.out.println("\n--- SPACE MISSION DETAILS ---");
        for (Map.Entry<Integer, String> entry : missions.entrySet()) {
            System.out.println("Mission ID: " + entry.getKey()
                    + " | Mission: " + entry.getValue());
        }

        // HASHSET - Store Unique Destinations
        HashSet<String> destinations = new HashSet<>();
        destinations.add("Mars");
        destinations.add("Moon");
        destinations.add("Jupiter");
        destinations.add("Mars");

        System.out.println("\n--- UNIQUE SPACE DESTINATIONS ---");
        for (String planet : destinations) {
            System.out.println("Destination: " + planet);
        }

        System.out.println("\n================================================");
        System.out.println("     MISSION COLLECTIONS LOADED SUCCESSFULLY!");
        System.out.println("================================================");
    }
}
