import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class TicketingOfficeJUnitTest {

    private TicketingOffice office;

    @BeforeEach
    public void setUp() {
        office = new TicketingOffice("Blue", 20.0, 15.0);
    }

    @Test
    public void testConstructor() {
        assertEquals("Blue", office.getColor());
        assertEquals(20.0, office.getLength());
        assertEquals(15.0, office.getWidth());
        assertEquals("Ticketing Office", office.getBuildingType());
    }

    @Test
    public void testSetSize() {
        office.setSize(25.0, 18.0);
        assertEquals(25.0, office.getLength());
        assertEquals(18.0, office.getWidth());
    }

    @Test
    public void testSetColor() {
        office.setColor("Red");
        assertEquals("Red", office.getColor()); 
    }

    @Test
    public void testSetBuildingType() {
        office.setBuildingType("Ticketing Office");
        assertEquals("Ticketing Office", office.getBuildingType());
    }

    
    @Test
    void testToString() {
        String expectedString = "\nBuilding Type: Ticketing Office \nColor: Blue \nSize: 20.0 x 15.0\n";
        String actualString = office.toString();
        System.out.println("Expected: " + expectedString);
        System.out.println("Actual: " + actualString);
        assertEquals(expectedString, actualString);
    }
    
    @Test
    public void testBuildingTypeDefaultValue() {
        assertEquals("Ticketing Office", office.getBuildingType());
    }
    
    
}
