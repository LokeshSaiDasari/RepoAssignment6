/*
 * Class: CMSC203 
 * Instructor: Ahmed Tarek
 * Description: Performs JUnit tests on the TicketingOffice class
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
import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TicketingOfficeJUnitTest {

    private TicketingOffice office;

    /**
     * Sets up TicketingOffice before each test.
     */
    @BeforeEach
    void setUp() {
        office = new TicketingOffice("Red", 30.0, 20.0);
    }
    
    /**
     * Tests the constructor and initial values of TicketingOffice.
     */
    @Test
    void testConstructor() {
        assertEquals("Red", office.getColor());
        assertEquals(30.0, office.getLength(), 0.001);
        assertEquals(20.0, office.getWidth(), 0.001);
        assertEquals("Ticketing Office", office.getBuildingType());
    }
	
    /**
     * Tests setting size of TicketingOffice.
     */
    @Test
    void testSetSize() {
        office.setSize(40.0, 25.0);
        assertEquals(40.0, office.getLength(), 0.001);
        assertEquals(25.0, office.getWidth(), 0.001);
    }
	
    /**
     * Tests setting color of TicketingOffice.
     */
    @Test
    void testSetColor() {
        office.setColor("Blue");
        assertEquals("Blue", office.getColor());
    }


    /**
     * Tests setting building type of TicketingOffice.
     */
    @Test
    void testSetBuildingType() {
        office.setBuildingType("Main Office");
        assertEquals("Main Office", office.getBuildingType());
    }

      
    /**
     * Tests the toString method of TicketingOffice.
     */
    @Test
    void testToString() {
        String result = office.toString();
        assertTrue(result.contains("Red"));
        assertTrue(result.contains("30.00"));
        assertTrue(result.contains("20.00"));
        assertTrue(result.contains("Ticketing Office"));
    }	
    
}
