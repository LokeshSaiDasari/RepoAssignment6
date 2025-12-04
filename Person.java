/*
 * Class: CMSC203 
 * Instructor: Ahmed Tarek
 * Description: Defines an Abstract class Person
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
public abstract class Person {
    private String name;
    private int age;
    private int yearsWorked;

    /**
     * Constructor for a Person with the given name, age, and years worked.
     * @param name        a person's name
     * @param age         a person's age
     * @param yearsWorked the number of years the person has worked
     */
    public Person(String name, int age, int yearsWorked) {
        this.name = name;
        this.age = age;
        this.yearsWorked = yearsWorked;
     }

    /**
     * @return name of the person
     */
    public String getName() {
        return name;
    }

    /**
     * @return the age of the person
     */
    public int getAge() {
        return age;
    }

    /**
     * @return the number of years the person has worked
     */
    public int getYearsWorked() {
        return yearsWorked;
    }

}