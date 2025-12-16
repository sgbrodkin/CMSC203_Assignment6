import java.util.InputMismatchException;

public class Ticket {
    private double basePrice;
    private String dayOfWeek;
    private int age;

    public Ticket(String dayOfWeek, double basePrice, int age) {
        this.basePrice = basePrice;
        this.age = age;
        this.dayOfWeek = dayOfWeek.toLowerCase();
    }
    
    public double calculatePrice() {
    	DayOfWeek day;
    	double price = basePrice;
    	double discount = 0;
    	discount+=DayOfWeek.valueOf(dayOfWeek.toUpperCase()).getDiscount();
    	if(age==1||age==2) {
    		discount+=.1;
    	} else if(age==4) {
    		discount+=.05;
    	} else if(age!=3) {
    		throw new InputMismatchException("Please enter a valid type");
    	}
    	return price*(1-discount);
    }

    // Display the ticket details
    public void displayTicketDetails() {
        System.out.printf("Ticket Details: [Age: %d, Day: %s, Price: $%.2f]%n",
                          age, dayOfWeek.substring(0, 1).toUpperCase() + dayOfWeek.substring(1), calculatePrice());
    }

    @Override
    public String toString() {
    	switch(age) {
    	case 1:
    		return String.format("Ticket [Day: %s, Ticket type: Child, Price: $%.2f]",
                dayOfWeek.substring(0, 1).toUpperCase() + dayOfWeek.substring(1), 
                calculatePrice());
    	case 2:
    		return String.format("Ticket [Day: %s, Ticket type: Student, Price: $%.2f]",
                dayOfWeek.substring(0, 1).toUpperCase() + dayOfWeek.substring(1), 
                calculatePrice());
    	case 3:
    		return String.format("Ticket [Day: %s, Ticket type: Adult, Price: $%.2f]",
                dayOfWeek.substring(0, 1).toUpperCase() + dayOfWeek.substring(1), 
                calculatePrice());
    	case 4:
    		return String.format("Ticket [Day: %s, Ticket type: Senior, Price: $%.2f]",
                dayOfWeek.substring(0, 1).toUpperCase() + dayOfWeek.substring(1), 
                calculatePrice());
    		default:
    			throw new InputMismatchException("Age error in ticket.toString.");
    	}
    }
        
        
}
