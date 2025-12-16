public class Clerk extends Person {
    private String job;

    public Clerk(String name, int age, int yearsWorked, String job) {
        super(name, age, yearsWorked);
        this.job = job;
    }

    public String getJob() {
        return job;
    }

    
    @Override
    public String toString() {
        return "Name: " + this.getName() + "\nAge: " + this.getAge() + "\nYears Worked: " + this.getYearsWorked() + "\nJob: " + job;      
    }   
     
}
