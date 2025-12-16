import java.util.Objects;

public class Horse implements Animal {
	
	//instance variables
	private String name;
    private int age;
    private String species;
    private String color;
    
    //constructor
    public Horse(String name, int age, String species, String color) {
        this.name = name;
        this.age = age;
        this.species = species;
        this.color = color;
    }
    @Override
    public void move() {
    	
    }
    
    @Override
    public void makeSound() {
    	
    }
    @Override
    public String getName() {
    	return name;
    }

    @Override
    public int getAge() {
    	return age;
    }
    public String getSpecies() {
    	return species;
    }
    public String getColor() {
    	return color;
    }
	
    @Override
	public boolean equals (Object a2) {
    	if(a2==null) {
    		return false;
    	}
		if(super.equals(a2)) {
			return true;
		}
		if(!(a2 instanceof Horse)) {
			return false;
		}
		if(((Horse) a2).getName().equalsIgnoreCase(name)&&((Horse) a2).getAge()==age&&((Horse) a2).getSpecies().equalsIgnoreCase(species)&&((Horse) a2).getColor().equalsIgnoreCase(color)) {
			return true;
		}
		return false;
    }
    
    @Override
   	public Horse clone() {
       	Horse h2 = new Horse(this.name, this.age, this.species, this.color);
       	return h2;
    }
    
    @Override
	public String toString() {
    	return "Name: " + name + "\nAge: " + age + "\nSpecies: " + species + "\nColor: " + color;
    }
   
 
}
