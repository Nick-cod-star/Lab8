/**
 * It manages the carpet cost calculation using a RoomSize object.
 * @author Cristian Paraschiv
 * @version v1/0
 * @since 05/01/2026
 */
public class CarpetCost {
    private RoomSize size;
    private double costPerSqFt;

    /**
     * Initiating a CarpetCost object using the RoomSize object and the cost per square foot.
     * Applying safe copying via the RoomSize copy constructor to prevent privacy leaks.
     * @param area The RoomSize object representing the room.
     * @param cost The cost of the carpet per square foot.
     */
    public CarpetCost(RoomSize area, double cost) {
        if (area != null) {
            size = new RoomSize(area);
        }
        costPerSqFt = cost;
    }

    /**
     * Calculating the total cost of carpeting the room.
     * @return The total cost of the carpet.
     */
    public double getCost() {
        return size.getArea() * costPerSqFt;
    }

    /**
     * Returns a string representation of the carpet cost details.
     * @return Formatted string containing the room information, 
     * cost per sq ft, and total cost.
     */
    @Override
    public String toString() {
        return String.format("%s\nThe cost per sq ft is: $%,.2f\nThe total cost is: $%,.2f", 
                             size, costPerSqFt, getCost());
    }
}