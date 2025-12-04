/*
 * Class: CMSC203 
 * Instructor: Ahmed Tarek
 * Description: Defines a Circus object, which implements the Building interface.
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
import java.util.ArrayList;
import java.util.List;

public class Circus {
    private List<Animal> animals;
    private List<Person> persons;
    private List<Building> buildings;
    private List<Ticket> tickets;

    public Circus() {
        animals = new ArrayList<>();
        persons = new ArrayList<>();
        buildings = new ArrayList<>();
        tickets = new ArrayList<>();
    }
    
    /**
     * Adds Building objects to the respective ArrayList
     * @param building
     */
    public void addBuilding(Building building) {
        buildings.add(building);
    }

    /**
     * Displays Building objects from the ArrayList
     */
    public void displayAllBuildings() {
        for (Building b : buildings) {
            System.out.println(b);
        }
    }
    
    /**
     * Adds Person objects to the respective ArrayList
     * @param person
     */
    public void addPerson(Person person) {
        persons.add(person);
    }

    /**
     *  Displays Person objects from the ArrayList
     */
    public void displayAllPersons() {
        for (Person p : persons) {
            System.out.println(p);
        }
    }

    /**
     *  Add Animal objects to the respective ArrayList
     */
    public void addAnimal(Animal animal) {
        animals.add(animal);
    }

    /**
     * Displays the Animal objects from the ArrayList
     */
    public void displayAllAnimals() {
        for (Animal a : animals) {
            System.out.println(a);
        }
    }
    /** 
     * @return list of animals in the circus
     */
    public List<Animal> getAnimals() {
        return animals;
    }

    /** 
     * @return list of persons in the circus 
     */
    public List<Person> getPersons() {
        return persons;
    }

    /** 
     * @return list of buildings in the circus 
     */
    public List<Building> getBuildings() {
        return buildings;
    }

    /** 
     * @return list of tickets in the circus
     */
    public List<Ticket> getTickets() {
        return tickets;
    }

    /**
     * Performs selection sort on the list of animals based on their age
     */
    public void sortAnimalsByAge() {
        for (int i = 0; i < animals.size() - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < animals.size(); j++) {
                if (animals.get(j).getAge() < animals.get(minIndex).getAge()) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                Animal temp = animals.get(i);
                animals.set(i, animals.get(minIndex));
                animals.set(minIndex, temp);
            }
        }
    }
    
    /**
     * Performs selection sort to sort animals from the list based on their name
     */
    public void sortAnimalsByName() {
        for (int i = 0; i < animals.size() - 1; i++) {
            int minIndex = i;
            for (int j = i + 1; j < animals.size(); j++) {
                String nameJ = animals.get(j).getName();
                String nameMin = animals.get(minIndex).getName();
                if (nameJ.compareToIgnoreCase(nameMin) < 0) {
                    minIndex = j;
                }
            }
            if (minIndex != i) {
                Animal temp = animals.get(i);
                animals.set(i, animals.get(minIndex));
                animals.set(minIndex, temp);
            }
        }
    }
    
    /**
     * Searches for an animal by name
     * @param name
     * @return Animal object
     */
    public Animal searchAnimalByName(String name) {
        for (Animal a : animals) {
            if (a.getName().equalsIgnoreCase(name)) {
                System.out.println("Animal found: " + a);
                return a;
            }
        }
        System.out.println("No animal found with name: " + name);
        return null;
    }
    
    /**
     * Adds a ticket to the internal tickets list.
     * @param ticket the ticket to be added
     */
    public void addTicket(Ticket ticket) {
        tickets.add(ticket);
    }

    /**
     * Generates a new ticket based on the given day of week, base price, and age.
     * @param dayOfWeek the day of the week
     * @param basePrice the base price of the ticket
     * @param age       the customer's age
     * @return the Ticket that was created
     */
    public Ticket generateTicket(String dayOfWeek, double basePrice, int age) {
        Ticket ticket = new Ticket(dayOfWeek, basePrice, age);  // Pass dayOfWeek, basePrice, age to Ticket constructor
        addTicket(ticket);
        return ticket;
    }
    
    /**
     * Displays all tickets by printing each ticket's toString().
     */
    public void displayAllTickets() {
        for (Ticket t : tickets) {
            System.out.println(t);
        }
    }
}
