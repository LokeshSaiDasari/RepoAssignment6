/*
 * Class: CMSC203 
 * Instructor: Ahmed Tarek
 * Description: Performs JUnit tests on the Lion class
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

public class LionJUnitTest {

    private Lion lion;

    /**
     * Sets up the default Lion before each test
     */
    @BeforeEach
    void setUp() {
        lion = new Lion("Simba", 6, "Panthera leo", "Golden");
    }

    /**
     * Tests the getter for the name attribute
     */
    @Test
    void testGetName() {
        assertEquals("Simba", lion.getName());
    }

    /**
     * Tests for equality between objects based on their attributes
     */
    @Test
    void testEqualsWithSameAttributes() {
        Lion sameLion = new Lion("Simba", 6, "Panthera leo", "Golden");
        assertEquals(lion, sameLion);
    }

}
