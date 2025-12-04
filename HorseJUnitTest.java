/*
 * Class: CMSC203 
 * Instructor: Ahmed Tarek
 * Description: Performs JUnit tests on the Horse class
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

public class HorseJUnitTest {

    private Horse horse;

    /**
     * Sets up the default Horse before each test
     */
    @BeforeEach
    void setUp() {
        horse = new Horse("Spirit", 4, "Mustang", "Brown");
    }

    /**
     * Tests the getter for the age attribute
     */
    @Test
    void testGetAge() {
        assertEquals(4, horse.getAge());
    }

    /**
     * Tests to ensure inequality of objects which have different age attributes
     */
    @Test
    void testNotEqualsWithDifferentAge() {
        Horse different = new Horse("Spirit", 5, "Mustang", "Brown");
        assertNotEquals(horse, different);
    }

    /**
     * Tests to ensure the toStringOutput contains all the values of the Horse attributes
     */
    @Test
    void testToStringContainsAllFields() {
        String toStringOutput = horse.toString();
        assertTrue(toStringOutput.contains("Spirit"));
        assertTrue(toStringOutput.contains("4"));
        assertTrue(toStringOutput.contains("Mustang"));
        assertTrue(toStringOutput.contains("Brown"));
    }
}
