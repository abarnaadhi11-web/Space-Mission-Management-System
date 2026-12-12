// Custom Exception
class InvalidMissionException extends Exception {
    InvalidMissionException(String message) {
        super(message);
    }
}

public class Main {
    public static void main(String[] args) {

        System.out.println("================================================");
        System.out.println("          SPACE MISSION MANAGEMENT SYSTEM");
        System.out.println("================================================");

        // TRY-CATCH Example
        System.out.println("\n--- SPACECRAFT FUEL CALCULATION ---");
        try {
            int totalFuel = 1000;
            int spacecraftCount = 0;
            int fuelPerSpacecraft = totalFuel / spacecraftCount;
            System.out.println("Fuel per spacecraft: " + fuelPerSpacecraft);
        } catch (ArithmeticException e) {
            System.out.println("Error: Spacecraft count cannot be zero!");
        }

        // CUSTOM EXCEPTION Example
        System.out.println("\n--- MISSION VALIDATION ---");
        try {
            int missionDuration = 0;
            if (missionDuration <= 0) {
                throw new InvalidMissionException(
                    "Mission duration must be greater than zero."
                );
            }
            System.out.println("Mission approved successfully!");
        } catch (InvalidMissionException e) {
            System.out.println("Custom Exception: " + e.getMessage());
        } finally {
            System.out.println("\nMission validation process completed.");
        }

        System.out.println("\n================================================");
        System.out.println("       SPACE MISSION SYSTEM EXECUTED SUCCESSFULLY");
        System.out.println("================================================");
    }
}
