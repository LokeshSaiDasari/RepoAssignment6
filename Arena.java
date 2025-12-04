/*
 * Class: CMSC203 
 * Instructor: Ahmed Tarek
 * Description: Defines an Arena object, which implements the Building interface.
 * Due: 12/03/2005
 * Platform/compiler: Javac
 * I pledge that I have completed the programming  
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Lokesh Sai Dasari
*/

/**
 * @author Lokesh Sai Dasari
 * @version 1.0
 */
public class Arena implements Building {
    //instance variables
    private String color;
    private double length;
    private double width;
    private String buildingType;

    /**
     * Constructor for an Arena object with the given color, length, and width.
     * @param color  the color of the arena
     * @param length the length of the arena
     * @param width  the width of the arena
     */
    public Arena(String color, double length, double width) {
        this.color = color;
        this.length = length;
        this.width = width;
        this.buildingType = "Arena";
    }

    /**
     * Sets the size of the arena with the provided length and width.
     * @param length the new length
     * @param width  the new width
     */
    @Override
    public void setSize(double length, double width) {
        this.length = length;
        this.width = width;
    }

    /**
     * @return the arena length
     */
    @Override
    public double getLength() {
        return length;
    }

    /**
     * @return the arena width
     */
    @Override
    public double getWidth() {
        return width;
    }
    
    /**
     * Sets the color of the arena.
     * @param color the new color
     */
    @Override
    public void setColor(String color) {
        this.color = color;
    }

    /**
     * @return the arena color
     */
    @Override
    public String getColor() {
        return color;
    }

    /**
     * Sets the type of the building.
     * @param type the new building type
     */
    @Override
    public void setBuildingType(String type) {
        this.buildingType = type;
    }

    /**
     * @return the building type
     */
    @Override
    public String getBuildingType() {
        return buildingType;
    }
   
    /**
     * @return a descriptive string of the arena
     */
    @Override
    public String toString() {
        return String.format("Arena[color=%s, length=%.2f, width=%.2f, type=%s]", 
        		color, length, width, buildingType);
    }
 
}
