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

    public void addBuilding(Building b) {
    	buildings.add(b);
    }
    
    public void displayBuilding(Building b) {
    	System.out.print(b.toString());
    }
    
    public void addPerson(Person p) {
    	persons.add(p);
    }
    
    public void displayPerson(Person p) {
    	System.out.print(p.toString());
    }
   
    public void addAnimal(Animal a) {
    	animals.add(a);
    }
    
    public void displayAnimal (Animal a) {
    	System.out.print(a.toString());
    }

    // Selection sort to sort animals by age
    public void sortAnimalsByAge() {
    	for(int i = 0; i<animals.size(); i++) {
    		int min = Integer.MAX_VALUE;
    		int minLoc = 0;
    		for(int j = i; j<animals.size(); j++) {
    			if(animals.get(j).getAge()<min) {
    				min = animals.get(j).getAge();
    				minLoc = j;
    			}
    		}
    		Animal temp = animals.get(i);
    		animals.set(i, animals.get(minLoc));
    		animals.set(minLoc, temp);
    	}
    }
    
    // Selection sort to sort animals by name
    public void sortAnimalsByName() {
    	for(int i = 0; i<animals.size(); i++) {
    		String min = animals.get(0).getName();
    		int minLoc = 0;
    		for(int j = i; j<animals.size(); j++) {
    			if(animals.get(j).getName().compareToIgnoreCase(min)>0) {
    				min = animals.get(j).getName();
    				minLoc = j;
    			}
    		}
    		Animal temp = animals.get(i);
    		animals.set(i, animals.get(minLoc));
    		animals.set(minLoc, temp);
    	}
    }
    
    // Search for an animal by name
    public Animal searchAnimalByName(String n) {
    	for(int i = 0; i<animals.size(); i++) {
    		if(animals.get(i).getName().equalsIgnoreCase(n)){
    			return animals.get(i);
    		}
    	}
    	System.out.print("No animal of that name found");
    	return null;
    }
    
    public void displayAllAnimals() {
    	for(Animal a: animals) {
    		displayAnimal(a);
    	}
    }
    
    public void displayAllPersons() {
    	for(Person p: persons) {
    		displayPerson(p);
    	}
    }
    
    public void displayAllBuildings() {
    	for(Building b: buildings) {
    		displayBuilding(b);
    	}
    }
    
    public void addTicket(Ticket t) {
    	tickets.add(t);
    }

    public List<Animal> getAnimals(){
    	return animals;
    }
    
    public List<Person> getPersons(){
    	return persons;
    }
    
    public List<Building> getBuildings(){
    	return buildings;
    }
    // Generate ticket
    public Ticket generateTicket(String dayOfWeek, double basePrice, int age) {
        Ticket ticket = new Ticket(dayOfWeek, basePrice, age);  // Pass dayOfWeek, basePrice, age to Ticket constructor
        addTicket(ticket);
        return ticket;
    }
}
