import java.util.LinkedList;
import java.util.Queue;

/**
 * =========================================================================
 * Use Case 5: Booking Request (First-Come-First-Served)
 * =========================================================================
 * * Description:
 * This class demonstrates handling booking requests using a Queue to
 * ensure fair, first-come-first-served processing.
 * * @version 5.0
 */

// --- NEW: Reservation Model ---
/**
 * CLASS - Reservation
 * Represents a booking request made by a guest.
 */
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

// --- NEW: Booking Queue Manager ---
/**
 * CLASS - BookingRequestQueue
 * Manages the intake of reservations using a FIFO structure.
 */
class BookingRequestQueue {
    /** * LinkedList is used here as the implementation for the Queue interface.
     */
    private Queue<Reservation> requestQueue;

    public BookingRequestQueue() {
        this.requestQueue = new LinkedList<>();
    }

    /** Adds a request to the end of the queue. */
    public void addRequest(Reservation reservation) {
        requestQueue.offer(reservation);
    }

    /** Retrieves and removes the next request from the front. */
    public Reservation getNextRequest() {
        return requestQueue.poll();
    }

    /** Checks if there are still requests to process. */
    public boolean hasPendingRequests() {
        return !requestQueue.isEmpty();
    }
}

// --- MAIN CLASS ---
public class HotelBookingApp {

    public static void main(String[] args) {
        // Display application header
        System.out.println("Booking Request Queue\n");

        // Initialize components
        BookingRequestQueue bookingQueue = new BookingRequestQueue();

        // Create simulated booking requests
        Reservation r1 = new Reservation("Abhi", "Single");
        Reservation r2 = new Reservation("Subha", "Double");
        Reservation r3 = new Reservation("Vanmathi", "Suite");

        // Add requests to the queue (Simulating arrival order)
        bookingQueue.addRequest(r1);
        bookingQueue.addRequest(r2);
        bookingQueue.addRequest(r3);

        // Process and display queued booking requests in FIFO order
        while (bookingQueue.hasPendingRequests()) {
            Reservation next = bookingQueue.getNextRequest();
            System.out.println("Processing booking for Guest: " + next.getGuestName() +
                    ", Room Type: " + next.getRoomType());
        }
    }
}