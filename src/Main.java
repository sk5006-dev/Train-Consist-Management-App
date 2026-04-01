import java.util.ArrayList;
import java.util.List;

/**
 * ============================================================
 * MAIN CLASS - Main
 * ============================================================
 *
 * Use Case 2: Add Passenger Bogies to Train
 *
 * Description:
 * This class demonstrates how passenger bogies can be
 * managed dynamically using ArrayList operations.
 *
 * At this stage, the application:
 * - Adds new bogies to the train
 * - Removes existing bogies
 * - Checks for bogie availability
 * - Displays the final consist
 *
 * This maps CRUD operations using ArrayList.
 *
 * @author Developer
 * @version 2.0
 */
public class Main {

    public static void main(String[] args) {
        System.out.println("=====================================");
        System.out.println("=== UC2 - Add Passenger Bogies to Train ===");
        System.out.println("=====================================\n");

        List<String> passengerBogies = new ArrayList<>();

        passengerBogies.add("Sleeper");
        passengerBogies.add("AC Chair");
        passengerBogies.add("First Class");

        System.out.println("Passenger bogies after addition: " + passengerBogies);

        passengerBogies.remove("AC Chair");
        System.out.println("Passenger bogies after removal: " + passengerBogies);

        System.out.println("Sleeper exists: " + passengerBogies.contains("Sleeper"));
        System.out.println("Final passenger bogie list: " + passengerBogies);
    }
}
