import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Scanner;

import static org.junit.jupiter.api.Assertions.*;

class CircusDriverAppJUnitTest {
    private Circus circus;

    @BeforeEach
    void setUp() {
        circus = new Circus();
    }

    @Test
    void testAddDog() {
        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");
        circus.addAnimal(dog);

        List<Animal> animals = circus.getAnimals();
        assertEquals(1, animals.size());
        assertTrue(animals.get(0) instanceof Dog);
        assertEquals("Shila", animals.get(0).getName());
    }

    @Test
    void testAddBird() {
        Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");
        circus.addAnimal(bird);

        List<Animal> animals = circus.getAnimals();
        assertEquals(1, animals.size());
        assertTrue(animals.get(0) instanceof Bird);
        assertEquals("Tweety", animals.get(0).getName());
    }

    @Test
    void testDisplayAnimals() {
        Dog dog = new Dog("Shila", 3, "Golden Retriever", "Brown");
        Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");
        circus.addAnimal(dog);
        circus.addAnimal(bird);

        // Test display 
        circus.displayAllAnimals();
    }

    @Test
    void testSortAnimalsByAge() {
        circus.addAnimal(new Dog("Shila", 5, "Golden Retriever", "Brown"));
        circus.addAnimal(new Bird("Tweety", 2, "Canary", "Yellow"));

        circus.sortAnimalsByAge();

        List<Animal> animals = circus.getAnimals();
        assertEquals("Tweety", animals.get(0).getName());
        assertEquals("Shila", animals.get(1).getName());
    }

    @Test
    void testSortAnimalsByName() {
        circus.addAnimal(new Dog("Zoe", 3, "Labrador", "Black"));
        circus.addAnimal(new Bird("Amy", 2, "Parrot", "Green"));

        circus.sortAnimalsByName();

        List<Animal> animals = circus.getAnimals();
        assertEquals("Amy", animals.get(0).getName());
        assertEquals("Zoe", animals.get(1).getName());
    }

    @Test
    void testSearchAnimalByName() {
        Dog dog = new Dog("Buddy", 3, "Golden Retriever", "Brown");
        Bird bird = new Bird("Tweety", 2, "Canary", "Yellow");
        circus.addAnimal(dog);
        circus.addAnimal(bird);

        // Test positive case
        circus.searchAnimalByName("Buddy");

        // Test negative case
        circus.searchAnimalByName("Unknown");
    }

   
    @Test
    void testAddAndDisplayTickets() {
        Ticket ticket = circus.generateTicket("MONDAY", 100.0, 12);
        assertNotNull(ticket);

    }
}



