public class Acrobatic extends Person {
    private String job;

    public Acrobatic(String name, int age, int yearsWorked, String job) {
    	super(name, age, yearsWorked);
    	this.job = job;
    }

    public String getJob() {
        return job;
    }

    @Override
    public String toString() {
        String a = "";
        a+="Name: " + this.getName() +"\nAge: " + this.getAge() + "\nYears Worked: " + this.getYearsWorked() +"\nJob: " + job;
        return a;
    }   
  
}
