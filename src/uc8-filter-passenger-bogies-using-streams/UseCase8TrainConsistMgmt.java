import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================
 * MAIN CLASS - UseCase8TrainConsistMgmt
 * ============================================================
 *
 * Use Case 8: Filter Passenger Bogies Using Streams
 *
 * Description:
 * This class filters passenger bogies based on seating
 * capacity using Java Stream API.
 *
 * At this stage, the application:
 * - Creates a list of bogies
 * - Converts list into stream
 * - Applies filter condition
 * - Collects filtered result
 * - Displays qualifying bogies
 *
 * This maps functional filtering using Streams.
 *
 * @author Developer
 * @version 8.0
 */
public class UseCase8TrainConsistMgmt {

    static class Bogie {
        String name;
        int capacity;

        Bogie(String name, int capacity) {
            this.name = name;
            this.capacity = capacity;
        }

        @Override
        public String toString() {
            return name + " - Capacity: " + capacity;
        }
    }

    static List<Bogie> filterByCapacityGreaterThan(List<Bogie> bogies, int threshold) {
        return bogies.stream()
                .filter(bogie -> bogie.capacity > threshold)
                .toList();
    }

    public static void main(String[] args) {
        System.out.println("==========================================");
        System.out.println("=== UC8 - Filter Passenger Bogies Using Streams ===");
        System.out.println("==========================================\n");

        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 56));
        bogies.add(new Bogie("First Class", 24));
        bogies.add(new Bogie("Luxury AC", 80));

        List<Bogie> filteredBogies = filterByCapacityGreaterThan(bogies, 60);

        System.out.println("Original bogies:");
        for (Bogie bogie : bogies) {
            System.out.println(bogie);
        }

        System.out.println("\nFiltered bogies with capacity greater than 60:");
        for (Bogie bogie : filteredBogies) {
            System.out.println(bogie);
        }
    }
}
