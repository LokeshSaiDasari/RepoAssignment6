/*
 * Class: CMSC203 
 * Instructor: Ahmed Tarek
 * Description: Performs JUnit tests on the Circus and CircusDriverApp behaviors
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
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class CircusDriverAppJUnitTest {
    private Circus circus;

    /**
     * Sets up a new Circus before each test.
     */
    @BeforeEach
    void setUp() {
        circus = new Circus();
    }
    
    /*
     * Tests the adding of a dog to the circus. 
     */
    @Test
    void testAddDog() {
        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");
        circus.addAnimal(dog);
        
        List<Animal> animals = circus.getAnimals();
        assertEquals(1, animals.size());
        assertTrue(animals.get(0) instanceof Dog);
        assertEquals("Shila", animals.get(0).getName());
    }

    /**
     * Tests whether a bird is added to the circus in the correct way.
     */
    @Test
    void testAddBird() {
        Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");
        circus.addAnimal(bird);
        
        List<Animal> animals = circus.getAnimals();
        assertEquals(1, animals.size());
        assertTrue(animals.get(0) instanceof Bird);
        assertEquals("Tweety", animals.get(0).getName());
    }

    /**
     * Tests whether the animals are displayed in the correct manner.
     */
    @Test
    void testDisplayAnimals() {
        circus.addAnimal(new Dog("Dog1", 2, "Breed1", "Black"));
        circus.addAnimal(new Bird("Bird1", 1, "Species1", "White"));
        int before = circus.getAnimals().size();
        circus.displayAllAnimals(); // just ensure no exception
        int after = circus.getAnimals().size();
        assertEquals(before, after);
    }
    /**
     * Tests whether animals are properly sorted by age.
     */
    @Test
    void testSortAnimalsByAge() {
        circus.addAnimal(new Dog("OldDog", 10, "Hound", "Brown"));
        circus.addAnimal(new Dog("Puppy", 1, "Hound", "Black"));
        circus.addAnimal(new Dog("MiddleDog", 5, "Hound", "White"));

        circus.sortAnimalsByAge();
        List<Animal> animals = circus.getAnimals();
        
        assertEquals("Puppy", animals.get(0).getName());
        assertEquals("MiddleDog", animals.get(1).getName());
        assertEquals("OldDog", animals.get(2).getName());
    }

    /**
     * Tests whether the animals are sorted correctly.
     */
    @Test
    void testSortAnimalsByName() {
        circus.addAnimal(new Dog("Charlie", 3, "Breed", "Brown"));
        circus.addAnimal(new Dog("Bella", 4, "Breed", "Black"));
        circus.addAnimal(new Dog("Alex", 2, "Breed", "White"));

        circus.sortAnimalsByName();
        List<Animal> animals = circus.getAnimals();
        assertEquals("Alex", animals.get(0).getName());
        assertEquals("Bella", animals.get(1).getName());
        assertEquals("Charlie", animals.get(2).getName());
    }

    /**
     * Tests whether searching for an animal by name occurs correctly.
     */
    @Test
    void testSearchAnimalByName() {
        circus.addAnimal(new Dog("Max", 4, "Breed", "Brown"));
        circus.addAnimal(new Dog("Rocky", 5, "Breed", "Black"));

        Animal found = circus.searchAnimalByName("Max");
        assertNotNull(found);
        assertEquals("Max", found.getName());

        Animal notFound = circus.searchAnimalByName("Ghost");
        assertNull(notFound);
    }

    /**
     * Tests adding tickets via generateTicket and displaying them.
     */
    @Test
    public void testAddAndDisplayTickets() {
        Ticket t1 = circus.generateTicket("MONDAY", 20.0, 10);
        Ticket t2 = circus.generateTicket("FRIDAY", 25.0, 30);

        List<Ticket> tickets = circus.getTickets();
        assertEquals(2, tickets.size());
        assertSame(t1, tickets.get(0));
        assertSame(t2, tickets.get(1));

        circus.displayAllTickets(); // ensure no exception
    }
}



