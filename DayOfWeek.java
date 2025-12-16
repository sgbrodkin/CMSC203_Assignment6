//Each day has a specific discount rate associated with it.
//Weekdays have 10% discount, weekends have no discount
public enum DayOfWeek {
    MONDAY(0.10), 
    TUESDAY(0.10),
	WEDNESDAY(0.10),
	THURSDAY(0.10),
	FRIDAY(0.10),
	SATURDAY(0.0),
    SUNDAY(0.0);

    private final double discount; // instance variable

    //Constructor for the DayOfWeek enum
    DayOfWeek(double discount) {
        this.discount = discount;
    }

    //Public method provides access to the discount value associated with a specific enum constant.
    public double getDiscount() {
        return discount;
    }
    public String toString() {
    	switch(this.ordinal()) {
    		case 0:
    			return "Monday";
    		case 1:
    			return "Tuesday";
    		case 2:
    			return "Wednesday";
    		case 3:
    			return "Thursday";
    		case 4:
    			return "Friday";
    		case 5:
    			return "Saturday";
    		case 6:
    			return "Sunday";
    		default:
    			return "Oops";
    	}
    }
}

