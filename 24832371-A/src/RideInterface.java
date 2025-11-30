import java.util.Comparator;

/**
 * Interface defining ride operations
 * Tianyi Li - 24832371
 */
public interface RideInterface {
    // Queue operations
    void addVisitorToQueue(Visitor visitor);
    void removeVisitorFromQueue();
    void printQueue();
    
    // Ride history operations
    void addVisitorToHistory(Visitor visitor);
    boolean checkVisitorFromHistory(Visitor visitor);
    int numberOfVisitors();
    void printRideHistory();
    
    // Ride operation
    void runOneCycle();
    
    // Sorting
    void sortRideHistory(Comparator<Visitor> comparator);
}