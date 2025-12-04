/*
 * Class: CMSC203 
 * Instructor: Ahmed Tarek
 * Description: Defines the attributes and methods of the Clerk class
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
public class Clerk extends Person {
    private String job;

    /**
     * Constructor for a Clerk object with the given details.
     * @param name        the clerk's name
     * @param age         the clerk's age
     * @param yearsWorked the number of years the clerk has worked
     * @param job         the job or position of the clerk
     */
    public Clerk(String name, int age, int yearsWorked, String job) {
        super(name, age, yearsWorked);
        this.job = job;
    }

    /**
     * @return the job description
     */
    public String getJob() {
    	return job;
    }
    
    /**
     * Returns a formatted string representing the following.
     * @return name, age, years worked, and job
     */
    @Override
    public String toString() {
        return String.format("Name: %s\nAge: %d\nYears Worked: %d\nJob: %s", getName(), getAge(), getYearsWorked(),
        		job);      
    }   
     
}
