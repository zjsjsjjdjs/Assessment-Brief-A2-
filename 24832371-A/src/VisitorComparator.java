import java.util.Comparator;

/**
 * Comparator for sorting visitors by multiple criteria
 * Tianyi Li - 24832371
 */
public class VisitorComparator implements Comparator<Visitor> {
    
    @Override
    public int compare(Visitor v1, Visitor v2) {
        // First compare by age (younger first)
        int ageComparison = Integer.compare(v1.getAge(), v2.getAge());
        if (ageComparison != 0) {
            return ageComparison;
        }
        
        // If same age, compare by name alphabetically
        int nameComparison = v1.getName().compareTo(v2.getName());
        if (nameComparison != 0) {
            return nameComparison;
        }
        
        // If same name, compare by ticket type
        return v1.getTicketType().compareTo(v2.getTicketType());
    }
}