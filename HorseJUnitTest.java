import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class HorseJUnitTest {

    private Horse horse;

    @BeforeEach
    void setUp() {
        horse = new Horse("Spirit", 4, "Mustang", "Brown");
    }

    @Test
    void testGetName() {
        assertEquals("Spirit", horse.getName());
    }

    @Test
    void testGetAge() {
        assertEquals(4, horse.getAge());
    }

    @Test
    void testEqualsWithSameAttributes() {
        Horse sameHorse = new Horse("Spirit", 4, "Mustang", "Brown");
        assertEquals(horse, sameHorse);
    }

    @Test
    void testNotEqualsWithDifferentName() {
        Horse different = new Horse("Shadow", 4, "Mustang", "Brown");
        assertNotEquals(horse, different);
    }

    @Test
    void testNotEqualsWithDifferentAge() {
        Horse different = new Horse("Spirit", 5, "Mustang", "Brown");
        assertNotEquals(horse, different);
    }

    @Test
    void testNotEqualsWithDifferentSpecies() {
        Horse different = new Horse("Spirit", 4, "Arabian", "Brown");
        assertNotEquals(horse, different);
    }

    @Test
    void testNotEqualsWithDifferentColor() {
        Horse different = new Horse("Spirit", 4, "Mustang", "Black");
        assertNotEquals(horse, different);
    }

    @Test
    void testNotEqualsWithNull() {
        assertNotEquals(horse, null);
    }

    @Test
    void testNotEqualsWithDifferentClass() {
        assertNotEquals(horse, "Some String");
    }

    @Test
    void testToStringContainsAllFields() {
        String toStringOutput = horse.toString();
        assertTrue(toStringOutput.contains("Spirit"));
        assertTrue(toStringOutput.contains("4"));
        assertTrue(toStringOutput.contains("Mustang"));
        assertTrue(toStringOutput.contains("Brown"));
    }
}
