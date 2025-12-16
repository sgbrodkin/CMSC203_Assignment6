import java.util.InputMismatchException;
import java.util.Scanner;

public class CircusDriverApp {
    public static void main(String[] args) {
        Circus circus = new Circus();
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        System.out.println("Welcome to Bob's Circus Management System!");

        while (!exit) {
            try {
                // Display menu
                System.out.println("\nMenu:");
                System.out.println("1. Add Animal");
                System.out.println("2. Add Person");
                System.out.println("3. Add Building");
                System.out.println("4. Generate Ticket");
                System.out.println("5. Display All Animals");
                System.out.println("6. Display All Persons");
                System.out.println("7. Display All Buildings");
                System.out.println("8. Sort Animals by Age");
                System.out.println("9. Sort Animals by Name");
                System.out.println("10. Search Animal by Name");
                System.out.println("11. Exit\n");

                System.out.print("Choose an option: ");
              
                // Use validateInput method
                int choice = 0;
                boolean validInput = false;

                // Retry until valid input is received
                while (!validInput) {
                    try {
                        int input;
                        input = validateInput(scanner);
                        if(input<1||input>11) {
                        	throw new CustomInputMismatchException("Please enter a number between 1 and 11, inclusive");
                        } else {
                        	validInput = true;
                        }
                    } catch (CustomInputMismatchException e) {
                        System.out.print(e.errorMessage);
                    }
                }
   

                switch (choice) {
                    case 1:
                        handleAddAnimal(circus, scanner);
                        break;
                    case 2:
                        handleAddPerson(circus, scanner);
                        break;
                    case 3:
                        handleAddBuilding(circus, scanner);
                        break;
                    case 4:
                        handleGenerateTicket(scanner);
                        break;
                    case 5:
                        System.out.println("Displaying all animals:");
                        System.out.println("----------------------");
                        circus.displayAllAnimals();
                        break;
                    case 6:
                        System.out.println("Displaying all persons:");
                        System.out.println("----------------------");
                        circus.displayAllPersons();
                        break;
                    case 7:
                        System.out.println("Displaying all buildings:");
                        System.out.println("------------------------");
                        circus.displayAllBuildings();
                        break;
                    case 8:
                        System.out.println("Sorting animals by age...");
                        circus.sortAnimalsByAge();
                        System.out.println("Animals sorted by age.");
                        break;
                    case 9:
                        System.out.println("Sorting animals by name...");
                        circus.sortAnimalsByName();
                        System.out.println("Animals sorted by name.");
                        break;                       
                    case 10:
                        System.out.print("Enter the name of the animal to search: ");
                        scanner.nextLine(); // Consume the leftover newline
                        String searchName = scanner.nextLine();
                        circus.searchAnimalByName(searchName);
                        break;
                    case 11:
                        exit = true;
                        System.out.println("Exiting Bob's Circus Management System. Goodbye!\n");
                        break;
                    default:
                        System.out.println("Invalid option. Please choose again.");
                }
       
                } catch (Exception e) {
		            System.out.println("An unexpected error occurred: " + e.getMessage());
		            e.printStackTrace();
                } 
            
        }

        scanner.close();
    }

    
    private static int validateInput(Scanner scanner) throws CustomInputMismatchException {
        try {
        	int choice;
            choice = scanner.nextInt();
            scanner.nextLine();
            return choice;
        } catch (InputMismatchException e) {
            throw new CustomInputMismatchException();
        }
    }
    
    private static void handleAddAnimal(Circus c, Scanner s) {
    	int animalType;
    	String name;
    	int age;
    	String species;
    	String color;
    	boolean validInput = false;
    	do{
    		System.out.println("What animal to add?\n1. Bird\n2. Dog\n3. Horse 4. Lion");
    			animalType = validateInput(s);
    			switch(animalType) {
    				case 1:
    					System.out.println("Please enter the bird's name.");
    					name = s.nextLine();
    					System.out.println("Please enter the bird's age.");
    					age = validateInput(s);
    					System.out.println("Please enter the bird's species.");
    					species = s.nextLine();
    					System.out.println("Please enter the bird's color.");
    					color = s.nextLine();
    					if(age<=0) {
    						throw new InputMismatchException("Age must be greater than 0.");
    					}
    					c.addAnimal(new Bird(name, age, species, color));
    					validInput = true;
    				case 2:
    					System.out.println("Please enter the dog's name.");
    					name = s.nextLine();
    					System.out.println("Please enter the dog's age.");
    					age = validateInput(s);
    					System.out.println("Please enter the dog's species.");
    					species = s.nextLine();
    					System.out.println("Please enter the dog's color.");
    					color = s.nextLine();
    					if(age<=0) {
    						throw new InputMismatchException("Age must be greater than 0.");
    					}
    					c.addAnimal(new Bird(name, age, species, color));
    					validInput = true;
    				case 3:
    					System.out.println("Please enter the horse's name.");
    					name = s.nextLine();
    					System.out.println("Please enter the horse's age.");
    					age = validateInput(s);
    					System.out.println("Please enter the horse's species.");
    					species = s.nextLine();
    					System.out.println("Please enter the horse's color.");
    					color = s.nextLine();
    					if(age<=0) {
    						throw new InputMismatchException("Age must be greater than 0.");
    					}
    					c.addAnimal(new Bird(name, age, species, color));
    					validInput = true;
    				case 4:
    					System.out.println("Please enter the lion's name.");
    					name = s.nextLine();
    					System.out.println("Please enter the lion's age.");
    					age = validateInput(s);
    					System.out.println("Please enter the lion's species.");
    					species = s.nextLine();
    					System.out.println("Please enter the lion's color.");
    					color = s.nextLine();
    					if(age<=0) {
    						throw new InputMismatchException("Age must be greater than 0.");
    					}
    					c.addAnimal(new Bird(name, age, species, color));
    					validInput = true;
    				default:
    					throw new InputMismatchException("Please select a valid animal.");
    			}
    	} while(!validInput);
    }
	
    public static void handleAddPerson(Circus c, Scanner s) {
    	int personType;
    	String name;
    	int yearsWorked;
    	int age;
    	String job;
    	System.out.println("Please enter the type of person to add:\n1. Acrobatic \n2. Clerk");
    	personType = validateInput(s);
    	s.nextLine();
    	switch(personType) {
    		case 1:
    			System.out.println("Please enter the acrobat's name: ");
    			name = s.nextLine();
    			System.out.println("Please enter the acrobat's age: ");
    			age = validateInput(s);
    			System.out.println("Please enter the acrobat's years worked: ");
    			yearsWorked = validateInput(s);
    			System.out.println("Please enter the acrobat's job: ");
    			job = s.nextLine();
    			if(age<=0||yearsWorked<0) {
    				throw new InputMismatchException("Age must be greater than 0 and years worked must be non-negative.");
    			}
    			c.addPerson(new Acrobatic(name, age, yearsWorked, job));
    		case 2: 
    			System.out.println("Please enter the clerk's name: ");
    			name = s.nextLine();
    			System.out.println("Please enter the clerk's age: ");
    			age = validateInput(s);
    			System.out.println("Please enter the clerk's years worked: ");
    			yearsWorked = validateInput(s);
    			System.out.println("Please enter the clerk's job: ");
    			job = s.nextLine();
    			if(age<=0||yearsWorked<0) {
    				throw new InputMismatchException("Age must be greater than 0 and years worked must be non-negative.");
    			}
    			c.addPerson(new Clerk(name, age, yearsWorked, job));
    		default:
    			throw new InputMismatchException("Please select a valid type of person.");
    	}
    }
	
    public static void handleAddBuilding(Circus c, Scanner s) {
    	int buildingType;
    	String color;
    	double length;
    	double width;
    	System.out.println("Please enter the type of building: \n1. Arena\n2. Ticketing Office ");
    	buildingType = validateInput(s);
    	switch(buildingType) {
    		case 1:
    			System.out.println("Please enter the building's color: ");
    			color = s.nextLine();
    			System.out.println("Please enter the building's length: ");
    			length = validateInput(s);
    			System.out.println("Please enter the building's width: ");
    			width = validateInput(s);
    			if(length<=0||width<=0) {
    				throw new InputMismatchException("Side length cannot be less than or equal to 0");
    			}
    			c.addBuilding(new Arena(color, length, width));
    		case 2:
    			System.out.println("Please enter the building's color: ");
    			color = s.nextLine();
    			System.out.println("Please enter the building's length: ");
    			length = validateInput(s);
    			System.out.println("Please enter the building's width: ");
    			width = validateInput(s);
    			if(length<=0||width<=0) {
    				throw new InputMismatchException("Side length cannot be less than or equal to 0");
    			}
    			c.addBuilding(new TicketingOffice(color, length, width));
    		default:
    			throw new InputMismatchException("Please select a valid building type.");
    	}
    }




    private static void handleGenerateTicket(Scanner scanner) {
        double totalAmount = 0;
        double basePrice;
        StringBuilder ticketDetails = new StringBuilder();
        boolean addMoreTickets = true;

        System.out.print("\nEnter ticket base price: ");
        basePrice = scanner.nextDouble();
        scanner.nextLine();

        ticketDetails.append(String.format("Regular ticket price: $%.2f%n%n", basePrice));

        while (addMoreTickets) {
            // Select day of the week
            System.out.println("\nSelect day of the week:");
            for (int i = 0; i < DayOfWeek.values().length; i++) {
                DayOfWeek day = DayOfWeek.values()[i];
                if (day.getDiscount() > 0) {
                    System.out.printf("%d. %s (%.0f%% discount)%n", i + 1, day, day.getDiscount() * 100);
                } else {
                    System.out.printf("%d. %s%n", i + 1, day);
                }
            }
            System.out.print("\nEnter your choice: ");
            int dayChoice = validateInput(scanner);
            scanner.nextLine();

            if (dayChoice < 1 || dayChoice > DayOfWeek.values().length) {
                System.out.println("Invalid choice. Please select a valid day.");
                continue;
            }

            DayOfWeek selectedDay = DayOfWeek.values()[dayChoice - 1];
            double dayDiscount = selectedDay.getDiscount();

            // Select customer type
            System.out.println("\nEnter customer type:");
            System.out.println("1. Child (10% discount)");
            System.out.println("2. Student (10% discount)");
            System.out.println("3. Adult");
            System.out.println("4. Senior (5% discount)");
            System.out.print("\nEnter your choice: ");
            int customerType = validateInput(scanner);
            scanner.nextLine();

            double customerDiscount = 0.0;
            String customerTypeName = "";
            switch (customerType) {
                case 1:
                    customerDiscount = 0.10;
                    customerTypeName = "child";
                    break;
                case 2:
                    customerDiscount = 0.10;
                    customerTypeName = "student";
                    break;
                case 3:
                    customerTypeName = "adult";
                    break;
                case 4:
                    customerDiscount = 0.05;
                    customerTypeName = "senior";
                    break;
                default:
                    System.out.println("Invalid customer type. Please try again.");
                    continue;
            }

            // Select seat location
            System.out.println("\nSeat Location in the Arena:");
            System.out.println("1. Lower level");
            System.out.println("2. T-level (double ticket price)");
            System.out.println("3. Upper level (5% discount)");
            System.out.print("\nEnter your choice: ");
            int seatLocation = validateInput(scanner);
            scanner.nextLine();

            double seatMultiplier = (seatLocation == 2) ? 2.0 : 1.0;
            double seatDiscount = (seatLocation == 3) ? 0.05 : 0.0;

            System.out.print("Enter number of tickets of this type: ");
            int numberOfTickets = validateInput(scanner);
            scanner.nextLine();
            // Calculate discounts and total price for this batch of tickets
            for(int i = 1; i<=numberOfTickets; i++) {
            	Ticket t1 = new Ticket(selectedDay.toString(), basePrice*seatMultiplier*(1-seatDiscount), customerType);
            	
            // Add to total amount
            	totalAmount+=t1.calculatePrice();
            // Append details of this batch to the ticket details
            	ticketDetails.append(t1.toString());
            }

            // Ask user to add more tickets
            System.out.print("\nDo you want to add more tickets? (y/n): ");
            String response = scanner.nextLine().trim().toLowerCase();
            addMoreTickets = response.equals("y");
        }

        // Display ticket calculation details
        System.out.println("\nTicket Calculation Details:");
        System.out.println("---------------------------");
        System.out.println(ticketDetails);

        // Display final total amount
        System.out.printf("Final Total Amount: $%.2f%n", totalAmount);
        System.out.println("Enjoy the show!");
    }


   
}
