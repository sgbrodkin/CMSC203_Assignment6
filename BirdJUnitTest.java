import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class BirdJUnitTest {

    private Bird bird;

    @BeforeEach
    void setUp() {
        bird = new Bird("Tweety", 2, "Canary", "Yellow");
    }

    @Test
    void testGetName() {
        assertEquals("Tweety", bird.getName());
    }

    @Test
    void testGetAge() {
        assertEquals(2, bird.getAge());
    }

    @Test
    void testEqualsWithSameAttributes() {
        Bird sameBird = new Bird("Tweety", 2, "Canary", "Yellow");
        assertEquals(bird, sameBird);
    }

    @Test
    void testNotEqualsWithDifferentName() {
        Bird different = new Bird("Polly", 2, "Canary", "Yellow");
        assertNotEquals(bird, different);
    }

    @Test
    void testNotEqualsWithDifferentAge() {
        Bird different = new Bird("Tweety", 3, "Canary", "Yellow");
        assertNotEquals(bird, different);
    }

    @Test
    void testNotEqualsWithDifferentSpecies() {
        Bird different = new Bird("Tweety", 2, "Parrot", "Yellow");
        assertNotEquals(bird, different);
    }

    @Test
    void testNotEqualsWithDifferentColor() {
        Bird different = new Bird("Tweety", 2, "Canary", "Green");
        assertNotEquals(bird, different);
    }

    @Test
    void testNotEqualsWithNull() {
        assertNotEquals(bird, null);
    }

    @Test
    void testNotEqualsWithDifferentClass() {
        assertNotEquals(bird, "Some String");
    }

    @Test
    void testToStringContent() {
        String toStringResult = bird.toString();
        assertTrue(toStringResult.contains("Tweety"));
        assertTrue(toStringResult.contains("2"));
        assertTrue(toStringResult.contains("Canary"));
        assertTrue(toStringResult.contains("Yellow"));
    }
}
