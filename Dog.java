/*
 * Class: CMSC203 
 * Instructor: Ahmed Tarek
 * Description: Defines a Dog class that implements the Animal interface.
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

public class Dog implements Animal, Cloneable {
    // Instance variables
    private String name;
    private int age;
    protected String species;
    protected String color;

    /**
     * Constructs for a Dog object with the given attributes.
     * @param name    the dog's name
     * @param age     the dog's age
     * @param species the dog's species
     * @param color   the dog's color
     */
    public Dog(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }

    /**
     * Displays how the dog moves.
     */
    @Override
    public void move() {
        System.out.println(name + " runs across the park.");
    }
	
    /**
     * Causes the dog to make a sound.
     */
    @Override
    public void makeSound() {
        System.out.println(name + " barks aggressively.");
    }

    /**
     * @return the dog's name
     */
    @Override
    public String getName() {
        return name;
    }
	
    /**
     * @return the dog's age
     */
    @Override
    public int getAge() {
        return age;
    }

    /**
     * @return a cloned dog object
     */
    @Override
    public Object clone() {
        return new Dog(name, age, species, color);
    }

    /**
     * Compares this dog to another object for logical equality.
     * @param dog2 the object to compare against
     * @return true if the objects are logically equal, false otherwise
     */
    @Override
    public boolean equals(Object dog2) {
        // Check for reference equality
        if (this == dog2) 
        	return true;
        // Check for null or different class
        if (dog2 == null || getClass() != dog2.getClass()) 
        	return false;
        // Compare fields for logical equality
        Dog dog = (Dog) dog2;
        if (this.age == dog.age && (this.name != null && this.name.equals(dog.name)) &&
        (this.species != null && this.species.equals(dog.species)) &&
        (this.color != null && this.color.equals(dog.color)))	
        	return true;
        else
        	return false;
    }

    /**
     * @return a descriptive string of the dog
     */
    @Override
    public String toString() {
        return String.format("Dog{name=%s, age=%d, species=%s, color=%s}", name, age, species, color);
    }
    
}    
