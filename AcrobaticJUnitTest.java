/*
 * Class: CMSC203 
 * Instructor: Ahmed Tarek
 * Description: Performs JUnit tests on the Acrobatic class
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

public class AcrobaticJUnitTest {

	/**
     * Tests the constructor and inherited getter methods of Acrobatic.
     */
    @Test
    public void testConstructorAndInheritedGetters() {
        // Create an instance of Acrobatic
        Acrobatic acrobatic = new Acrobatic("Mike Bell", 30, 8, "Trapeze Artist");

        // Test inherited fields and getters
        assertEquals("Mike Bell", acrobatic.getName());
        assertEquals(30, acrobatic.getAge());
        assertEquals(8, acrobatic.getYearsWorked());
        assertEquals("Trapeze Artist", acrobatic.getJob());
    }

    /**
     * Tests the toString method of Acrobatic.
     */
    @Test
    public void testToString() {
        Acrobatic acrobatic = new Acrobatic("Alice Brown", 35, 12, "Fire Breather");
        // Expected output 
        String expected = "Name: Alice Brown\nAge: 35\nYears Worked: 12\nJob: Fire Breather";
        assertEquals(expected, acrobatic.toString());
    }

}
