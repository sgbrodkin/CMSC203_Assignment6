import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class LionJUnitTest {

    private Lion lion;

    @BeforeEach
    void setUp() {
        lion = new Lion("Simba", 6, "Panthera leo", "Golden");
    }

    @Test
    void testGetName() {
        assertEquals("Simba", lion.getName());
    }

    @Test
    void testGetAge() {
        assertEquals(6, lion.getAge());
    }

    @Test
    void testEqualsWithSameAttributes() {
        Lion sameLion = new Lion("Simba", 6, "Panthera leo", "Golden");
        assertEquals(lion, sameLion);
    }

    @Test
    void testNotEqualsWithDifferentName() {
        Lion different = new Lion("Mufasa", 6, "Panthera leo", "Golden");
        assertNotEquals(lion, different);
    }

    @Test
    void testNotEqualsWithDifferentAge() {
        Lion different = new Lion("Simba", 7, "Panthera leo", "Golden");
        assertNotEquals(lion, different);
    }

    @Test
    void testNotEqualsWithDifferentSpecies() {
        Lion different = new Lion("Simba", 6, "Panthera tigris", "Golden");
        assertNotEquals(lion, different);
    }

    @Test
    void testNotEqualsWithDifferentColor() {
        Lion different = new Lion("Simba", 6, "Panthera leo", "Brown");
        assertNotEquals(lion, different);
    }

    @Test
    void testNotEqualsWithNull() {
        assertNotEquals(lion, null);
    }

    @Test
    void testNotEqualsWithDifferentClass() {
        assertNotEquals(lion, "Not a Lion");
    }

    @Test
    void testToStringContainsAllFields() {
        String output = lion.toString();
        assertTrue(output.contains("Simba"));
        assertTrue(output.contains("6"));
        assertTrue(output.contains("Panthera leo"));
        assertTrue(output.contains("Golden"));
    }
}
