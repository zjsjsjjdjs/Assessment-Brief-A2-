/**
 * Main class for Theme Park Management System
 * Tianyi Li - 24832371
 */
public class AssignmentTwo {
    
    public static void main(String[] args) {
        System.out.println("=== Theme Park Management System ===");
        System.out.println("Student: Tianyi Li (24832371)");
        
        AssignmentTwo assignment = new AssignmentTwo();
        
        // Execute all parts
        assignment.partThree();
        assignment.partFourA();
        assignment.partFourB();
        assignment.partFive();
        assignment.partSix();
        assignment.partSeven();
        
        System.out.println("\n=== All demonstrations completed ===");
    }
    
    public void partThree() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("PART 3: Queue Operations Demonstration");
        System.out.println("=".repeat(50));
        
        // Create ride operator
        Employee operator = new Employee("John Operator", 30, "john@themepark.com", 
                                       "E001", "Ride Operations", 50000);
        
        // Create a ride
        Ride rollerCoaster = new Ride("Thunder Roller", "Roller Coaster", 140, operator, 2);
        
        // Create visitors
        Visitor visitor1 = new Visitor("Alice", 25, "alice@email.com", "V001", "Standard", false);
        Visitor visitor2 = new Visitor("Bob", 30, "bob@email.com", "V002", "Premium", true);
        Visitor visitor3 = new Visitor("Charlie", 22, "charlie@email.com", "V003", "Standard", false);
        Visitor visitor4 = new Visitor("Diana", 28, "diana@email.com", "V004", "VIP", true);
        Visitor visitor5 = new Visitor("Eve", 35, "eve@email.com", "V005", "Standard", false);
        
        // Add visitors to queue
        rollerCoaster.addVisitorToQueue(visitor1);
        rollerCoaster.addVisitorToQueue(visitor2);
        rollerCoaster.addVisitorToQueue(visitor3);
        rollerCoaster.addVisitorToQueue(visitor4);
        rollerCoaster.addVisitorToQueue(visitor5);
        
        // Print queue
        rollerCoaster.printQueue();
        
        // Remove one visitor
        rollerCoaster.removeVisitorFromQueue();
        
        // Print queue again
        rollerCoaster.printQueue();
    }
    
    public void partFourA() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("PART 4A: Ride History Operations");
        System.out.println("=".repeat(50));
        
        // Create ride without operator for this demo
        Ride waterRide = new Ride("Splash Mountain", "Water Ride", 120, null, 4);
        
        // Create visitors
        Visitor visitor1 = new Visitor("Frank", 20, "frank@email.com", "V006", "Standard", false);
        Visitor visitor2 = new Visitor("Grace", 32, "grace@email.com", "V007", "Premium", true);
        Visitor visitor3 = new Visitor("Henry", 45, "henry@email.com", "V008", "VIP", true);
        Visitor visitor4 = new Visitor("Ivy", 19, "ivy@email.com", "V009", "Standard", false);
        Visitor visitor5 = new Visitor("Jack", 27, "jack@email.com", "V010", "Standard", true);
        
        // Add visitors to history
        waterRide.addVisitorToHistory(visitor1);
        waterRide.addVisitorToHistory(visitor2);
        waterRide.addVisitorToHistory(visitor3);
        waterRide.addVisitorToHistory(visitor4);
        waterRide.addVisitorToHistory(visitor5);
        
        // Check if visitor exists
        waterRide.checkVisitorFromHistory(visitor3);
        waterRide.checkVisitorFromHistory(new Visitor("Unknown", 0, "unknown", "V999", "Standard", false));
        
        // Print number of visitors
        waterRide.numberOfVisitors();
        
        // Print ride history using iterator
        waterRide.printRideHistory();
    }
    
    public void partFourB() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("PART 4B: Sorting Ride History");
        System.out.println("=".repeat(50));
        
        Ride ferrisWheel = new Ride("Sky Wheel", "Ferris Wheel", 100, null, 6);
        
        // Create visitors with different ages and names for sorting
        Visitor v1 = new Visitor("Zack", 35, "zack@email.com", "V011", "Standard", false);
        Visitor v2 = new Visitor("Alice", 22, "alice2@email.com", "V012", "Premium", true);
        Visitor v3 = new Visitor("Bob", 22, "bob2@email.com", "V013", "Standard", false);
        Visitor v4 = new Visitor("Charlie", 45, "charlie2@email.com", "V014", "VIP", true);
        Visitor v5 = new Visitor("Alice", 22, "alice3@email.com", "V015", "Standard", true);
        
        // Add visitors to history
        ferrisWheel.addVisitorToHistory(v1);
        ferrisWheel.addVisitorToHistory(v2);
        ferrisWheel.addVisitorToHistory(v3);
        ferrisWheel.addVisitorToHistory(v4);
        ferrisWheel.addVisitorToHistory(v5);
        
        System.out.println("Before sorting:");
        ferrisWheel.printRideHistory();
        
        // Sort using comparator
        ferrisWheel.sortRideHistory(new VisitorComparator());
        
        System.out.println("After sorting (by age, then name, then ticket type):");
        ferrisWheel.printRideHistory();
    }
    
    public void partFive() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("PART 5: Run Ride Cycle");
        System.out.println("=".repeat(50));
        
        // Create operator
        Employee operator = new Employee("Sarah Manager", 28, "sarah@themepark.com", 
                                       "E002", "Ride Operations", 55000);
        
        // Create ride with capacity of 3 riders per cycle
        Ride adventureRide = new Ride("Jungle Adventure", "Adventure", 130, operator, 3);
        
        // Create 10 visitors
        for (int i = 1; i <= 10; i++) {
            Visitor visitor = new Visitor("Visitor" + i, 20 + i, "visitor" + i + "@email.com", 
                                        "V10" + i, i % 3 == 0 ? "Premium" : "Standard", i % 2 == 0);
            adventureRide.addVisitorToQueue(visitor);
        }
        
        System.out.println("Initial queue:");
        adventureRide.printQueue();
        
        // Run one cycle
        adventureRide.runOneCycle();
        
        System.out.println("Queue after one cycle:");
        adventureRide.printQueue();
        
        System.out.println("Ride history after one cycle:");
        adventureRide.printRideHistory();
        
        // Run another cycle
        adventureRide.runOneCycle();
        
        System.out.println("Queue after two cycles:");
        adventureRide.printQueue();
    }
    
    public void partSix() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("PART 6: Export Ride History to File");
        System.out.println("=".repeat(50));
        
        Ride spaceRide = new Ride("Space Mission", "Simulator", 110, null, 4);
        
        // Create and add visitors
        String[] names = {"Luna", "Orion", "Nova", "Cosmo", "Stella"};
        for (int i = 0; i < 5; i++) {
            Visitor visitor = new Visitor(names[i], 25 + i, 
                                        names[i].toLowerCase() + "@email.com", 
                                        "V20" + i, 
                                        i % 2 == 0 ? "Premium" : "Standard", 
                                        i % 3 == 0);
            spaceRide.addVisitorToHistory(visitor);
        }
        
        // Export to file
        spaceRide.exportRideHistory("ride_history_export.csv");
        
        System.out.println("Exported data:");
        spaceRide.printRideHistory();
    }
    
    public void partSeven() {
        System.out.println("\n" + "=".repeat(50));
        System.out.println("PART 7: Import Ride History from File");
        System.out.println("=".repeat(50));
        
        Ride newRide = new Ride("New Attraction", "Thrill Ride", 125, null, 5);
        
        // Import from file
        newRide.importRideHistory("ride_history_export.csv");
        
        // Verify import
        newRide.numberOfVisitors();
        newRide.printRideHistory();
    }
}