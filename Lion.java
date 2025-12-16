import java.util.Objects;

public class Lion implements Animal {
	//instance variables
    private String name;
    private int age;
    private String species;
    private String color;

    //constructor
    public Lion(String name, int age, String species, String color) {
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
		if(!(a2 instanceof Lion)) {
			return false;
		}
		if(((Lion) a2).getName().equalsIgnoreCase(name)&&((Lion) a2).getAge()==age&&((Lion) a2).getSpecies().equalsIgnoreCase(species)&&((Lion) a2).getColor().equalsIgnoreCase(color)) {
			return true;
		}
		return false;
    }
	
    @Override
   	public Lion clone() {
       	Lion l2 = new Lion(this.name, this.age, this.species, this.color);
       	return l2;
    }
    
    @Override
	public String toString() {
    	return "Name: " + name + "\nAge: " + age + "\nSpecies: " + species + "\nColor: " + color;
    }

}
