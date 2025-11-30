import java.util.*;
import java.io.*;

/**
 * Ride class representing a theme park ride
 * Tianyi Li - 24832371
 */
public class Ride implements RideInterface {
    private String rideName;
    private String rideType;
    private int minHeight;
    private Employee operator;
    private int maxRider;
    private int numOfCycles;
    
    // Collections for queue and history
    private final Queue<Visitor> waitingLine;
    private final LinkedList<Visitor> rideHistory;
    
    // Default constructor
    public Ride() {
        this.rideName = "Unknown Ride";
        this.rideType = "Standard";
        this.minHeight = 120;
        this.operator = null;
        this.maxRider = 4;
        this.numOfCycles = 0;
        this.waitingLine = new LinkedList<>();
        this.rideHistory = new LinkedList<>();
    }
    
    // Parameterized constructor
    public Ride(String rideName, String rideType, int minHeight, Employee operator, int maxRider) {
        this.rideName = rideName;
        this.rideType = rideType;
        this.minHeight = minHeight;
        this.operator = operator;
        this.maxRider = maxRider;
        this.numOfCycles = 0;
        this.waitingLine = new LinkedList<>();
        this.rideHistory = new LinkedList<>();
    }
    
    // Getters and setters
    public String getRideName() {
        return rideName;
    }
    
    public void setRideName(String rideName) {
        this.rideName = rideName;
    }
    
    public String getRideType() {
        return rideType;
    }
    
    public void setRideType(String rideType) {
        this.rideType = rideType;
    }
    
    public int getMinHeight() {
        return minHeight;
    }
    
    public void setMinHeight(int minHeight) {
        this.minHeight = minHeight;
    }
    
    public Employee getOperator() {
        return operator;
    }
    
    public void setOperator(Employee operator) {
        this.operator = operator;
    }
    
    public int getMaxRider() {
        return maxRider;
    }
    
    public void setMaxRider(int maxRider) {
        this.maxRider = maxRider;
    }
    
    public int getNumOfCycles() {
        return numOfCycles;
    }
    
    // Part 3: Queue operations
    @Override
    public void addVisitorToQueue(Visitor visitor) {
        if (visitor != null) {
            waitingLine.add(visitor);
            System.out.println("Success: " + visitor.getName() + " added to queue for " + rideName);
        } else {
            System.out.println("Error: Cannot add null visitor to queue");
        }
    }
    
    @Override
    public void removeVisitorFromQueue() {
        if (!waitingLine.isEmpty()) {
            Visitor removed = waitingLine.poll();
            System.out.println("Success: " + removed.getName() + " removed from queue");
        } else {
            System.out.println("Error: Queue is empty, cannot remove visitor");
        }
    }
    
    @Override
    public void printQueue() {
        if (waitingLine.isEmpty()) {
            System.out.println("Queue for " + rideName + " is empty");
            return;
        }
        
        System.out.println("=== Queue for " + rideName + " ===");
        int position = 1;
        for (Visitor visitor : waitingLine) {
            System.out.println(position + ". " + visitor.getName() + " (ID: " + visitor.getVisitorId() + ")");
            position++;
        }
    }
    
    // Part 4A: Ride history operations
    @Override
    public void addVisitorToHistory(Visitor visitor) {
        if (visitor != null) {
            rideHistory.add(visitor);
            System.out.println("Success: " + visitor.getName() + " added to ride history");
        } else {
            System.out.println("Error: Cannot add null visitor to history");
        }
    }
    
    @Override
    public boolean checkVisitorFromHistory(Visitor visitor) {
        if (visitor == null) {
            System.out.println("Error: Cannot check null visitor");
            return false;
        }
        
        boolean found = rideHistory.contains(visitor);
        System.out.println("Check result: " + visitor.getName() + 
                          (found ? " found" : " not found") + " in ride history");
        return found;
    }
    
    @Override
    public int numberOfVisitors() {
        int count = rideHistory.size();
        System.out.println("Number of visitors in history: " + count);
        return count;
    }
    
    @Override
    public void printRideHistory() {
        if (rideHistory.isEmpty()) {
            System.out.println("Ride history for " + rideName + " is empty");
            return;
        }
        
        System.out.println("=== Ride History for " + rideName + " ===");
        Iterator<Visitor> iterator = rideHistory.iterator();
        int count = 1;
        while (iterator.hasNext()) {
            Visitor visitor = iterator.next();
            System.out.println(count + ". " + visitor.getName() + 
                             " (ID: " + visitor.getVisitorId() + 
                             ", Age: " + visitor.getAge() + 
                             ", Ticket: " + visitor.getTicketType() + ")");
            count++;
        }
    }
    
    // Part 4B: Sorting
    @Override
    public void sortRideHistory(Comparator<Visitor> comparator) {
        if (rideHistory.size() > 1) {
            rideHistory.sort(comparator);
            System.out.println("Success: Ride history sorted");
        } else {
            System.out.println("Info: Not enough visitors to sort");
        }
    }
    
    // Part 5: Run one cycle
    @Override
    public void runOneCycle() {
        // Check if operator is assigned
        if (operator == null) {
            System.out.println("Error: Cannot run ride - no operator assigned");
            return;
        }
        
        // Check if there are visitors in queue
        if (waitingLine.isEmpty()) {
            System.out.println("Error: Cannot run ride - no visitors in queue");
            return;
        }
        
        System.out.println("=== Running " + rideName + " for one cycle ===");
        System.out.println("Operator: " + operator.getName());
        System.out.println("Max riders per cycle: " + maxRider);
        
        int ridersThisCycle = 0;
        while (ridersThisCycle < maxRider && !waitingLine.isEmpty()) {
            Visitor rider = waitingLine.poll();
            rideHistory.add(rider);
            System.out.println("✓ " + rider.getName() + " is riding");
            ridersThisCycle++;
        }
        
        numOfCycles++;
        System.out.println("Cycle completed: " + ridersThisCycle + " visitors rode");
        System.out.println("Total cycles run: " + numOfCycles);
    }
    
    // Part 6: Export ride history to file
    public void exportRideHistory(String filename) {
        try (PrintWriter writer = new PrintWriter(new FileWriter(filename))) {
            for (Visitor visitor : rideHistory) {
                writer.println(visitor.getName() + "," + 
                             visitor.getAge() + "," + 
                             visitor.getEmail() + "," + 
                             visitor.getVisitorId() + "," + 
                             visitor.getTicketType() + "," + 
                             visitor.hasSeasonPass());
            }
            System.out.println("Success: Ride history exported to " + filename);
        } catch (IOException e) {
            System.out.println("Error: Failed to export ride history - " + e.getMessage());
        }
    }
    
    // Part 7: Import ride history from file
    public void importRideHistory(String filename) {
        int importedCount = 0;
        
        try (BufferedReader reader = new BufferedReader(new FileReader(filename))) {
            String line;
            while ((line = reader.readLine()) != null) {
                try {
                    String[] parts = line.split(",");
                    if (parts.length == 6) {
                        String name = parts[0];
                        int age = Integer.parseInt(parts[1]);
                        String email = parts[2];
                        String visitorId = parts[3];
                        String ticketType = parts[4];
                        boolean hasSeasonPass = Boolean.parseBoolean(parts[5]);
                        
                        Visitor visitor = new Visitor(name, age, email, visitorId, ticketType, hasSeasonPass);
                        rideHistory.add(visitor);
                        importedCount++;
                    }
                } catch (NumberFormatException e) {
                    System.out.println("Warning: Skipping invalid line - " + line);
                }
            }
            System.out.println("Success: Imported " + importedCount + " visitors from " + filename);
        } catch (IOException e) {
            System.out.println("Error: Failed to import ride history - " + e.getMessage());
        }
    }
    
    @Override
    public String toString() {
        return "Ride{" +
                "rideName='" + rideName + '\'' +
                ", rideType='" + rideType + '\'' +
                ", minHeight=" + minHeight +
                ", operator=" + (operator != null ? operator.getName() : "None") +
                ", maxRider=" + maxRider +
                ", numOfCycles=" + numOfCycles +
                ", waitingVisitors=" + waitingLine.size() +
                ", historyVisitors=" + rideHistory.size() +
                '}';
    }
}