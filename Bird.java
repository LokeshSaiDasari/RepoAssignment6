/*
 * Class: CMSC203 
 * Instructor: Ahmed Tarek
 * Description: Defines a Bird class that implements the Animal interface.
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

public class Bird implements Animal, Cloneable {
	//instance variables
    private String name;
    private int age;
    private String species;
    private String color;

    /**
     * Constructs for a Bird object with the given attributes.
     * @param name    the bird's name
     * @param age     the bird's age
     * @param species the bird's species
     * @param color   the bird's color
     */
    public Bird(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    /**
     * Displays how the bird moves.
     */
    @Override
    public void move() {
    	System.out.println(name + " is flying swiftly.");
    }
    
    /**
     * Causes the bird to make a sound.
     */
    @Override
    public void makeSound() {
        System.out.println(name + " chirps cheerfully.");
    }
	
    /**
     * @return the bird's name
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * @return the bird's age
     */
    @Override
    public int getAge() {
    	return age;
    }
	
    /**
     * @return a cloned Bird object
     */
    @Override
    public Object clone() {
        return new Bird(name, age, species, color);
    }
    
    /**
     * Compares this bird to another object for logical equality.
     * @param bird2 the object to compare against
     * @return true if the objects are logically equal, false otherwise
     */
    @Override
    public boolean equals(Object bird2) {
        // Check for reference equality
        if (this == bird2) 
        	return true;
        // Check for null or different class
        if (bird2 == null || this.getClass() != bird2.getClass()) 
        	return false;
        // Compare fields for logical equality
        Bird bird = (Bird) bird2;
        if (this.age == bird.age && (this.name != null && this.name.equals(bird.name)) &&
                (this.species != null && this.species.equals(bird.species)) &&
                (this.color != null && this.color.equals(bird.color)))	
                	return true;
                else
                	return false;
    }
	
    /**
     * @return a descriptive string of the bird
     */
    @Override
    public String toString() {
        return String.format("Bird{name=%s, age=%d, species=%s, color=%s}", name, age, species, color);
    } 
  
}
