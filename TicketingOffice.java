/*
 * Class: CMSC203 
 * Instructor: Ahmed Tarek
 * Description: Defines a TicketingOffice object, which implements the Building interface.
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
public class TicketingOffice implements Building {
	//instance variables
    private String color;
    private double length;
    private double width;
    private String buildingType;

    /**
     * Parameterized constructor that assigns a TicketingOffice with attribute values
     * @param color 
     * @param length
     * @param width
     */
    public TicketingOffice(String color, double length, double width) {
        this.color = color;
        this.length = length;
        this.width = width;
        this.buildingType = "Ticketing Office";
    }
    
    /**
     *  Sets the size of the ticketing office.
     */
    @Override
    public void setSize(double length, double width) {
        this.length = length;
        this.width = width;
    }
    
    /**
     * @return the length of the ticketing office.
     */
    @Override
    public double getLength() {
        return length;
    }


    /**
     * @return the width of the ticketing office.
     */
    @Override
    public double getWidth() {
        return width;
    }
    
    /**
     * Sets the color of the ticketing office.
     * @param color the new color
     */
    @Override
    public void setColor(String color) {
        this.color = color;
    }

    /**
     * @return the color of the ticketing office.
     */
    @Override
    public String getColor() {
        return color;
    }

    /**
     * Sets the building type.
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
     * @return a descriptive string of the ticketing office
     */
    @Override
    public String toString() {
        return String.format("TicketingOffice[color=%s, length=%.2f, width=%.2f, type=%s]", 
        		color, length, width, buildingType);
    }

}
