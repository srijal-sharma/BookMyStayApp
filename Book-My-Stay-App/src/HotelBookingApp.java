import java.util.*;

/**
 * =========================================================================
 * Use Case 6: Reservation Confirmation & Room Allocation
 * =========================================================================
 * * Description:
 * This class handles the safe allocation of rooms, ensuring uniqueness
 * via Sets and immediate synchronization with the Inventory.
 * * @version 6.0
 */

// --- Previous Models ---
class Reservation {
    private String guestName;
    private String roomType;
    public Reservation(String guestName, String roomType) {
        this.guestName = guestName;
        this.roomType = roomType;
    }
    public String getGuestName() { return guestName; }
    public String getRoomType() { return roomType; }
}

class RoomInventory {
    private Map<String, Integer> roomAvailability = new HashMap<>();
    public RoomInventory() {
        roomAvailability.put("Single", 5);
        roomAvailability.put("Double", 3);
        roomAvailability.put("Suite", 2);
    }
    public Map<String, Integer> getRoomAvailability() { return roomAvailability; }
    public void updateAvailability(String type, int count) { roomAvailability.put(type, count); }
}

class BookingRequestQueue {
    private Queue<Reservation> requestQueue = new LinkedList<>();
    public void addRequest(Reservation r) { requestQueue.offer(r); }
    public Reservation getNextRequest() { return requestQueue.poll(); }
    public boolean hasPendingRequests() { return !requestQueue.isEmpty(); }
}

// --- NEW: Allocation Service ---
class RoomAllocationService {
    /** Stores all allocated room IDs globally to prevent duplicate assignments. */
    private Set<String> allocatedRoomIds;

    /** Maps Room Type -> Set of assigned IDs for that specific type. */
    private Map<String, Set<String>> assignedRoomsByType;

    public RoomAllocationService() {
        allocatedRoomIds = new HashSet<>();
        assignedRoomsByType = new HashMap<>();
    }

    public void allocateRoom(Reservation reservation, RoomInventory inventory) {
        String type = reservation.getRoomType();
        Map<String, Integer> availability = inventory.getRoomAvailability();

        if (availability.containsKey(type) && availability.get(type) > 0) {
            // 1. Generate unique ID
            String roomId = generateRoomId(type);

            // 2. Record allocation to prevent reuse (Double-Booking Protection)
            allocatedRoomIds.add(roomId);
            assignedRoomsByType.computeIfAbsent(type, k -> new HashSet<>()).add(roomId);

            // 3. Update Inventory immediately (Synchronization)
            inventory.updateAvailability(type, availability.get(type) - 1);

            System.out.println("Booking confirmed for Guest: " + reservation.getGuestName() +
                    ", Room ID: " + roomId);
        } else {
            System.out.println("Booking failed for Guest: " + reservation.getGuestName() +
                    " (No availability for " + type + ")");
        }
    }

    private String generateRoomId(String roomType) {
        // Logic: TypeName + Next sequential number based on set size
        int currentAllocations = assignedRoomsByType.getOrDefault(roomType, new HashSet<>()).size();
        return roomType + "-" + (currentAllocations + 1);
    }
}

// --- MAIN CLASS ---
public class HotelBookingApp {
    public static void main(String[] args) {
        System.out.println("Room Allocation Processing\n");

        // Setup System
        RoomInventory inventory = new RoomInventory();
        BookingRequestQueue queue = new BookingRequestQueue();
        RoomAllocationService allocationService = new RoomAllocationService();

        // Simulate Incoming Requests (FIFO)
        queue.addRequest(new Reservation("Abhi", "Single"));
        queue.addRequest(new Reservation("Subha", "Single"));
        queue.addRequest(new Reservation("Vanmathi", "Suite"));

        // Process Queue
        while (queue.hasPendingRequests()) {
            Reservation request = queue.getNextRequest();
            allocationService.allocateRoom(request, inventory);
        }
    }
}