/*
 * Class: CMSC203 
 * Instructor: Ahmed Tarek
 * Description: Represents a single ticket purchase, including base price, day of week, and customer age.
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
public class Ticket {
    private double basePrice;
    private String dayOfWeek;
    private int age;

    /**
     * Constructs a Ticket with the given day of week, base price, and age.
     * @param dayOfWeek the day of the week
     * @param basePrice the base ticket price before discounts
     * @param age       the age of the ticket holder
     */
    public Ticket(String dayOfWeek, double basePrice, int age) {
        this.basePrice = basePrice;
        this.age = age;
        this.dayOfWeek = dayOfWeek.toLowerCase();
    }

    /**
     * Calculates the final ticket price based on day-of-week and age discounts.
     * Weekday discounts are applied first using the DayOfWeek enum, then age-based discounts.
     * @return the final discounted ticket price
     */
    public double calculatePrice() {
        double price = basePrice;

        // Apply day-of-week discount 
        try {
            DayOfWeek day = DayOfWeek.valueOf(dayOfWeek.toUpperCase());
            double dayDiscount = day.getDiscount(); 
            price *= (1 - dayDiscount);
        } catch (IllegalArgumentException e) {
        }
        // Apply age-based discounts
        if (age < 12) {
            // Child discount
            price *= 0.50;
        } else if (age <= 17) {
            // Teen discount
            price *= 0.80;
        } else if (age >= 65) {
            // Senior discount
            price *= 0.70;
        }

        return price;
    }

    /**
     * Displays ticket details, including age, formatted day, and calculated price.
     */
    public void displayTicketDetails() {
        System.out.printf("Ticket Details: [Age: %d, Day: %s, Price: $%.2f]%n",
                          age, dayOfWeek.substring(0, 1).toUpperCase() + dayOfWeek.substring(1), calculatePrice());
    }

    /**
     * @return a formatted string describing the ticket
     */
    @Override
    public String toString() {
        return String.format("Ticket [Day: %s, Age: %d, Price: $%.2f]",
                             dayOfWeek.substring(0, 1).toUpperCase() + dayOfWeek.substring(1), 
                             age, calculatePrice());
    }
}
