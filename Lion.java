/*
 * Class: CMSC203 
 * Instructor: Ahmed Tarek
 * Description: Defines a Lion class that implements the Animal interface.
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
public class Lion implements Animal {
	//instance variables
    private String name;
    private int age;
    private String species;
    private String color;

    /**
     * Constructs for a Lion object with the given attributes.
     * @param name    the lion's name
     * @param age     the lion's age
     * @param species the lion's species
     * @param color   the lion's color
     */
    public Lion(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    /**
     * Displays how the lion moves.
     */
    @Override
    public void move() {
        System.out.println(name + " sprints through the savanna");
    }
	
    /**
     * Causes the lion to make a sound.
     */
    @Override
    public void makeSound() {
        System.out.println(name + " unleashes a loud roar.");
    }

    /**
     * @return the lion's name
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * @return the lion's age
     */
    @Override
    public int getAge() {
        return age;
    }
  
    /**
     * Compares this Lion to another object for logical equality.
     * @param lion2 the object to compare against
     * @return true if equal, false otherwise
     */
    @Override
    public boolean equals(Object lion2) {
        // Check for reference equality
        if (this == lion2) 
        	return true;
        // Check for null or different class
        if (lion2 == null || getClass() != lion2.getClass()) 
        	return false;
        // Compare fields for logical equality
        Lion lion = (Lion) lion2;
        if (this.age == lion.age && (this.name != null && this.name.equals(lion.name)) &&
        (this.species != null && this.species.equals(lion.species)) && 
        (this.color != null && this.color.equals(lion.color)))	
        	return true;
        else
            return false;
    }	 
    
    /**
     * @return a descriptive string of the lion
     */
    @Override
    public String toString() {
        return String.format("Lion{name=%s, age=%d, species=%s, color=%s}", name, age, species, color);
    }

}
