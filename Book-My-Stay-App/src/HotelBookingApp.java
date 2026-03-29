import java.util.HashMap;
import java.util.Map;

/**
 * =========================================================================
 * Use Case 3: Centralized Room Inventory Management
 * =========================================================================
 * * Description:
 * This system demonstrates how room availability is managed using a
 * centralized inventory (HashMap) instead of scattered variables.
 * * @version 3.1
 */

// --- Domain Models ---
abstract class Room {
    protected int numberOfBeds;
    protected int squareFeet;
    protected double pricePerNight;

    public Room(int numberOfBeds, int squareFeet, double pricePerNight) {
        this.numberOfBeds = numberOfBeds;
        this.squareFeet = squareFeet;
        this.pricePerNight = pricePerNight;
    }

    public void displayRoomDetails() {
        System.out.println("Beds: " + numberOfBeds);
        System.out.println("Size: " + squareFeet + " sqft");
        System.out.println("Price per night: " + pricePerNight);
    }
}

class SingleRoom extends Room { public SingleRoom() { super(1, 250, 1500.0); } }
class DoubleRoom extends Room { public DoubleRoom() { super(2, 400, 2500.0); } }
class SuiteRoom extends Room { public SuiteRoom() { super(3, 750, 5000.0); } }

// --- Inventory Management ---
/**
 * CLASS - RoomInventory
 * This class acts as the single source of truth for room availability.
 */
class RoomInventory {
    /**
     * Stores available room count for each room type.
     * Key   -> Room type name
     * Value -> Available room count
     */
    private Map<String, Integer> roomAvailability;

    /**
     * Constructor initializes the inventory with default values.
     */
    public RoomInventory() {
        roomAvailability = new HashMap<>();
        initializeInventory();
    }

    /**
     * Initializes room availability data.
     */
    private void initializeInventory() {
        roomAvailability.put("Single Room", 5);
        roomAvailability.put("Double Room", 3);
        roomAvailability.put("Suite Room", 2);
    }

    public Map<String, Integer> getRoomAvailability() {
        return roomAvailability;
    }

    public void updateAvailability(String roomType, int count) {
        roomAvailability.put(roomType, count);
    }
}

// --- Main Application Class ---
public class HotelBookingApp {

    /**
     * Application entry point.
     */
    public static void main(String[] args) {
        System.out.println("Hotel Room Inventory Status\n");

        // Initialize components
        RoomInventory inventory = new RoomInventory();
        Map<String, Integer> availabilityMap = inventory.getRoomAvailability();

        // Create room objects to access their constant characteristics
        Room single = new SingleRoom();
        Room dual = new DoubleRoom();
        Room suite = new SuiteRoom();

        // Displaying Single Room Info
        System.out.println("Single Room:");
        single.displayRoomDetails();
        System.out.println("Available Rooms: " + availabilityMap.get("Single Room") + "\n");

        // Displaying Double Room Info
        System.out.println("Double Room:");
        dual.displayRoomDetails();
        System.out.println("Available Rooms: " + availabilityMap.get("Double Room") + "\n");

        // Displaying Suite Room Info
        System.out.println("Suite Room:");
        suite.displayRoomDetails();
        System.out.println("Available Rooms: " + availabilityMap.get("Suite Room"));
    }
}