/**
 * This java app represents the dimensions
 * and name of a specific room.
 * @author Cristian Paraschiv
 * @version v1.0
 * @since 05/01/2026
 */

public class RoomSize {
    private String name;
    private double length;
    private double width;

    /**
     * A new RoomSize it is initialized object with the specified name, length, and width.
     * @param inName  The name of the room.
     * @param inLen   The length of the room in feet.
     * @param inWidth The width of the room in feet.
     */
    public RoomSize(String inName, double inLen, double inWidth) {
        name = inName;
        length = inLen;
        width = inWidth;
    }

    /**
     * Copy constructor to create a safe copy of an existing RoomSize object.
     * * @param object1 The RoomSize object to copy.
     */
    public RoomSize(RoomSize object2) {
        if (object2 != null) {
            name = object2.name;
            length = object2.length;
            width = object2.width;
        }
    }

    /**
     * It calculates the total area of the room.
     * @return The area of the room in square feet.
     */
    public double getArea() {
        return length * width;
    }

    /**
     * It returns a string representation of the room size details.
     * @return Formatted string containing name, length, width, and area.
     */
     @Override
    public String toString() {
        return String.format("Room Name: %s\nLength: %.1f\nWidth: %.1f\nArea: %.2f", 
                             name, length, width, getArea());
    }
}