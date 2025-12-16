import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class DogJUnitTest {

    private Dog dog;

    @BeforeEach
    void setUp() {
        dog = new Dog("Buddy", 5, "Labrador", "Brown");
    }

    @Test
    void testGetName() {
        assertEquals("Buddy", dog.getName());
    }

    @Test
    void testGetAge() {
        assertEquals(5, dog.getAge());
    }

    @Test
    void testCloneCreatesEqualButDistinctObject() {
        Dog clonedDog = dog.clone();
        assertNotSame(dog, clonedDog);
        assertEquals(dog, clonedDog);
    }

    @Test
    void testEqualsSameFields() {
        Dog anotherDog = new Dog("Buddy", 5, "Labrador", "Brown");
        assertEquals(dog, anotherDog);
    }

    @Test
    void testEqualsDifferentFields() {
        Dog differentDog = new Dog("Max", 4, "Beagle", "Black");
        assertNotEquals(dog, differentDog);
    }

    @Test
    void testToStringIncludesFields() {
        String output = dog.toString();
        assertTrue(output.contains("Buddy"));
        assertTrue(output.contains("5"));
        assertTrue(output.contains("Labrador"));
        assertTrue(output.contains("Brown"));
    }
}
