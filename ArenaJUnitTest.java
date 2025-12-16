import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ArenaJUnitTest {

    private Arena arena;

    @BeforeEach
    void setUp() {
        arena = new Arena("Blue", 100.0, 50.0);
    }

    @Test
    void testConstructorAndInitialValues() {
        assertEquals("Blue", arena.getColor(), "Initial color is incorrect.");
        assertEquals(100.0, arena.getLength(), 0.001, "Initial length is incorrect.");
        assertEquals(50.0, arena.getWidth(), 0.001, "Initial width is incorrect.");
        assertEquals("Arena", arena.getBuildingType(), "Initial building type is incorrect.");
    }

    @Test
    void testSetSize() {
        arena.setSize(120.0, 60.0);
        assertEquals(120.0, arena.getLength(), 0.001, "Updated length is incorrect.");
        assertEquals(60.0, arena.getWidth(), 0.001, "Updated width is incorrect.");
    }

    @Test
    void testSetColor() {
        arena.setColor("Red");
        assertEquals("Red", arena.getColor(), "Updated color is incorrect.");
    }

    @Test
    void testSetBuildingType() {
        arena.setBuildingType("Arena");
        assertEquals("Arena", arena.getBuildingType(), "Updated building type is incorrect.");
    }

      
    @Test
    void testToString() {
        String expectedString = "\nBuilding Type: Arena \nColor: Blue \nSize: 100.0 x 50.0\n";
        String actualString = arena.toString();
        System.out.println("Expected: " + expectedString);
        System.out.println("Actual: " + actualString);
        assertEquals(expectedString, actualString);
    }
    
    
}
