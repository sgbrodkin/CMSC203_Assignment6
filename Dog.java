import java.util.Objects;

public class Dog implements Animal, Cloneable {
    // Instance variables
    private String name;
    private int age;
    protected String species;
    protected String color;

    // Constructor
    public Dog(String name, int age, String species, String color) {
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

    @Override
	public Dog clone() {
    	Dog d2 = new Dog(this.name, this.age, this.species, this.color);
    	return d2;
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
		if(!(a2 instanceof Dog)) {
			return false;
		}
		if(((Dog) a2).getName().equalsIgnoreCase(name)&&((Dog) a2).getAge()==age&&((Dog) a2).getSpecies().equalsIgnoreCase(species)&&((Dog) a2).getColor().equalsIgnoreCase(color)) {
			return true;
		}
		return false;
    }
    @Override
    public String toString() {
    	return "Name: " + name + "\nAge: " + age + "\nSpecies: " + species + "\nColor: " + color;
    }
    
}    
