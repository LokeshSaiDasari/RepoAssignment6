/*
 * Class: CMSC203 
 * Instructor: Ahmed Tarek
 * Description: Performs JUnit tests on the Bird class
 * Due: 12/03/2005
 * Platform/compiler: Javac
 * I pledge that I have completed the programming  
 * assignment independently. I have not copied the code 
 * from a student or any source. I have not given my code 
 * to any student.
   Print your Name here: Lokesh Sai Dasari
*/

/**
 * @version 1.0
 */
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BirdJUnitTest {

    private Bird bird;

    /**
     * Sets up the default Bird before each test
     */
    @BeforeEach
    void setUp() {
        bird = new Bird("Tweety", 2, "Canary", "Yellow");
    }

    /**
     * Tests the getter for the name attribute
     */
    @Test
    void testGetName() {
        assertEquals("Tweety", bird.getName());
    }

    /**
     * Tests to ensure equality of objects based on attributes
     */
    @Test
    void testEqualsWithSameAttributes() {
        Bird sameBird = new Bird("Tweety", 2, "Canary", "Yellow");
        assertEquals(bird, sameBird);
    }

    /**
     * Tests to ensure inequality with different name attributes
     */
    @Test
    void testNotEqualsWithDifferentName() {
        Bird different = new Bird("Polly", 2, "Canary", "Yellow");
        assertNotEquals(bird, different);
    }

}
