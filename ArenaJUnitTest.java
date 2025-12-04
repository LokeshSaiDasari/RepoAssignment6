/*
 * Class: CMSC203 
 * Instructor: Ahmed Tarek
 * Description: Performs JUnit tests on the Arena class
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

import static org.junit.jupiter.api.Assertions.*;

class ArenaJUnitTest {

    private Arena arena;

    /**
     * Sets up a default Arena before each test.
     */
    @BeforeEach
    void setUp() {
        arena = new Arena("Blue", 100.0, 50.0);
    }

    /**
     * Tests the constructor and initial values of the Arena.
     */
    @Test
    void testConstructorAndInitialValues() {
        assertEquals("Blue", arena.getColor(), "Initial color is incorrect.");
        assertEquals(100.0, arena.getLength(), 0.001, "Initial length is incorrect.");
        assertEquals(50.0, arena.getWidth(), 0.001, "Initial width is incorrect.");
        assertEquals("Arena", arena.getBuildingType(), "Initial building type is incorrect.");
    }

    /**
     * Tests setting the size of the Arena.
     */
    @Test
    void testSetSize() {
        arena.setSize(200.0, 80.0);
        assertEquals(200.0, arena.getLength(), 0.001);
        assertEquals(80.0, arena.getWidth(), 0.001);
    }

    /**
     * Tests setting the color of the Arena.
     */
    @Test
    void testSetColor() {
        arena.setColor("Red");
        assertEquals("Red", arena.getColor());
    }

    /**
     * Tests setting the building type of the Arena.
     */
    @Test
    void testSetBuildingType() {
        arena.setBuildingType("Main Arena");
        assertEquals("Main Arena", arena.getBuildingType());
    }
      
    /**
     * Tests the toString method of Arena.
     */
    @Test
    void testToString() {
        String result = arena.toString();
        assertTrue(result.contains("Blue"));
        assertTrue(result.contains("100.00"));
        assertTrue(result.contains("50.00"));
        assertTrue(result.contains("Arena"));
    }
}
