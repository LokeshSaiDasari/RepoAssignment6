/*
 * Class: CMSC203 
 * Instructor: Ahmed Tarek
 * Description: Performs JUnit tests on the Clerk class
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
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ClerkJUnitTest {

	/**
     * Tests the constructor and inherited getters of Clerk.
     */
    @Test
    public void testConstructorAndInheritedGetters() {
        // Create an instance of Clerk
        Clerk clerk = new Clerk("John Brown", 35, 10, "Office Manager");

        // Test inherited fields and getters
        assertEquals("John Brown", clerk.getName());
        assertEquals(35, clerk.getAge());
        assertEquals(10, clerk.getYearsWorked());
        assertEquals("Office Manager", clerk.getJob()); 
    }

    /**
     * Tests the toString method of Clerk.
     */
    @Test
    public void testToString() {
        Clerk clerk = new Clerk("John Brown", 35, 10, "Office Manager");
        String expected = "Name: John Brown\nAge: 35\nYears Worked: 10\nJob: Office Manager";
        assertEquals(expected, clerk.toString());
    }

}
