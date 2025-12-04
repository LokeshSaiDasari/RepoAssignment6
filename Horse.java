/*
 * Class: CMSC203 
 * Instructor: Ahmed Tarek
 * Description: Defines a Horse class that implements the Animal interface.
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
public class Horse implements Animal {
	
	//instance variables
	private String name;
    private int age;
    private String species;
    private String color;
    
    /**
     * Constructs for a Horse object with the given attributes.
     * @param name    the horse's name
     * @param age     the horse's age
     * @param species the horse's species
     * @param color   the horse's color
     */
    public Horse(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    /**
     * Displays how the horse moves.
     */
    @Override
    public void move() {
        System.out.println(name + " gallops across the field.");
    }
	
    /**
     * Causes the horse to make a sound.
     */
    @Override
    public void makeSound() {
        System.out.println(name + " neighs loudly.");
    }

    /**
     * @return the horse's name
     */
    @Override
    public String getName() {
        return name;
    }

    /**
     * @return the horse's age
     */
    @Override
    public int getAge() {
        return age;
    }
  
    /**
     * Compares this horse to another object for logical equality.
     * @param horse2 the object to compare against
     * @return true if equal, false otherwise
     */
    @Override
    public boolean equals(Object horse2) {
        // Check for reference equality
        if (this == horse2) 
        	return true;
        // Check for null or different class
        if (horse2 == null || getClass() != horse2.getClass()) 
        	return false;
        // Compare fields for logical equality
        Horse horse = (Horse) horse2;
        if (this.age == horse.age && (this.name != null && this.name.equals(horse.name)) &&
        (this.species != null && this.species.equals(horse.species)) && 
        (this.color != null && this.color.equals(horse.color)))	
        	return true;
        else
            return false;
    }	 
    
    /**
     * @return a descriptive string of the horse
     */
    @Override
    public String toString() {
        return String.format("Horse{name=%s, age=%d, species=%s, color=%s}", name, age, species, color);
    }
 
}
