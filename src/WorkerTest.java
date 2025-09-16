import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit test suite for Worker class
 * Tests inheritance from Person and Worker-specific functionality per requirements
 */
@DisplayName("Worker Class Tests")
public class WorkerTest {
    
    private Worker defaultWorker;
    private Worker fullWorker;
    private Worker basicWorker;
    
    @BeforeEach
    void setUp() {
        defaultWorker = new Worker();
        fullWorker = new Worker("Alice", "Johnson", "W001", "Ms.", 1990, 25.50);
        basicWorker = new Worker("Bob", "Wilson", "W002", 22.00);
    }
    
    @Test
    @DisplayName("Test default constructor")
    void testDefaultConstructor() {
        // Test inherited Person fields
        assertEquals("", defaultWorker.getFirstName());
        assertEquals("", defaultWorker.getLastName());
        assertEquals("", defaultWorker.getID());
        assertEquals("", defaultWorker.getTitle());
        assertEquals(1940, defaultWorker.getYOB());
        
        // Test Worker-specific field
        assertEquals(0.0, defaultWorker.getHourlyPayRate());
    }
    
    @Test
    @DisplayName("Test full constructor")
    void testFullConstructor() {
        // Test inherited Person fields
        assertEquals("Alice", fullWorker.getFirstName());
        assertEquals("Johnson", fullWorker.getLastName());
        assertEquals("W001", fullWorker.getID());
        assertEquals("Ms.", fullWorker.getTitle());
        assertEquals(1990, fullWorker.getYOB());
        
        // Test Worker-specific field
        assertEquals(25.50, fullWorker.getHourlyPayRate());
    }
    
    @Test
    @DisplayName("Test basic constructor")
    void testBasicConstructor() {
        assertEquals("Bob", basicWorker.getFirstName());
        assertEquals("Wilson", basicWorker.getLastName());
        assertEquals("W002", basicWorker.getID());
        assertEquals("", basicWorker.getTitle()); // Default from Person
        assertEquals(1940, basicWorker.getYOB()); // Default from Person
        assertEquals(22.00, basicWorker.getHourlyPayRate());
    }
    
    @Test
    @DisplayName("Test hourly pay rate setter with valid values")
    void testSetHourlyPayRateValid() {
        defaultWorker.setHourlyPayRate(20.0);
        assertEquals(20.0, defaultWorker.getHourlyPayRate());
        
        defaultWorker.setHourlyPayRate(0.0);
        assertEquals(0.0, defaultWorker.getHourlyPayRate());
    }
    
    @Test
    @DisplayName("Test hourly pay rate setter with invalid values")
    void testSetHourlyPayRateInvalid() {
        double originalRate = fullWorker.getHourlyPayRate();
        fullWorker.setHourlyPayRate(-5.0);
        assertEquals(originalRate, fullWorker.getHourlyPayRate()); // Should remain unchanged
    }
    
    @Test
    @DisplayName("Test calculateWeeklyPay - no overtime")
    void testCalculateWeeklyPayNoOvertime() {
        // Test 0 hours
        assertEquals(0.0, fullWorker.calculateWeeklyPay(0), 0.01);
        
        // Test negative hours
        assertEquals(0.0, fullWorker.calculateWeeklyPay(-5), 0.01);
        
        // Test normal hours (no overtime)
        assertEquals(25.50 * 30, fullWorker.calculateWeeklyPay(30), 0.01);
        assertEquals(25.50 * 40, fullWorker.calculateWeeklyPay(40), 0.01);
    }
    
    @Test
    @DisplayName("Test calculateWeeklyPay - with overtime")
    void testCalculateWeeklyPayWithOvertime() {
        // Test 45 hours (5 hours overtime)
        double regularPay = 40 * 25.50;
        double overtimePay = 5 * 25.50 * 1.5;
        double expectedTotal = regularPay + overtimePay;
        assertEquals(expectedTotal, fullWorker.calculateWeeklyPay(45), 0.01);
        
        // Test 50 hours (10 hours overtime)
        regularPay = 40 * 25.50;
        overtimePay = 10 * 25.50 * 1.5;
        expectedTotal = regularPay + overtimePay;
        assertEquals(expectedTotal, fullWorker.calculateWeeklyPay(50), 0.01);
    }
    
    @Test
    @DisplayName("Test displayWeeklyPay method exists and runs")
    void testDisplayWeeklyPayExists() {
        // This test ensures the method exists and can be called
        // In a real test environment, you might capture System.out to verify output
        assertDoesNotThrow(() -> fullWorker.displayWeeklyPay(40));
        assertDoesNotThrow(() -> fullWorker.displayWeeklyPay(45));
        assertDoesNotThrow(() -> fullWorker.displayWeeklyPay(0));
    }
    
    @Test
    @DisplayName("Test inherited Person methods")
    void testInheritedPersonMethods() {
        assertEquals("Alice Johnson", fullWorker.fullName());
        assertEquals("Ms. Alice Johnson", fullWorker.formalName());
        assertNotNull(fullWorker.getAge());
        
        // Test Person setters work on Worker
        fullWorker.setFirstName("Alicia");
        assertEquals("Alicia", fullWorker.getFirstName());
    }
    
    @Test
    @DisplayName("Test overridden toCSV method")
    void testOverriddenToCSV() {
        String csv = fullWorker.toCSV();
        
        // Should include Person fields plus hourly pay rate
        assertTrue(csv.contains("W001"));
        assertTrue(csv.contains("Alice"));
        assertTrue(csv.contains("Johnson"));
        assertTrue(csv.contains("Ms."));
        assertTrue(csv.contains("1990"));
        assertTrue(csv.contains("25.5"));
        
        // Verify it's longer than Person CSV
        Person person = new Person("Alice", "Johnson", "W001", "Ms.", 1990);
        assertTrue(csv.length() > person.toCSV().length());
    }
    
    @Test
    @DisplayName("Test overridden toJSON method")
    void testOverriddenToJSON() {
        String json = fullWorker.toJSON();
        
        // Check Person fields
        assertTrue(json.contains("\"ID\": \"W001\""));
        assertTrue(json.contains("\"firstName\": \"Alice\""));
        assertTrue(json.contains("\"lastName\": \"Johnson\""));
        assertTrue(json.contains("\"title\": \"Ms.\""));
        assertTrue(json.contains("\"YOB\": 1990"));
        
        // Check Worker-specific field
        assertTrue(json.contains("\"hourlyPayRate\": 25.5"));
    }
    
    @Test
    @DisplayName("Test overridden toXML method")
    void testOverriddenToXML() {
        String xml = fullWorker.toXML();
        
        assertTrue(xml.contains("<Worker>"));
        assertTrue(xml.contains("</Worker>"));
        assertTrue(xml.contains("<ID>W001</ID>"));
        assertTrue(xml.contains("<firstName>Alice</firstName>"));
        assertTrue(xml.contains("<lastName>Johnson</lastName>"));
        assertTrue(xml.contains("<hourlyPayRate>25.5</hourlyPayRate>"));
    }
    
    @Test
    @DisplayName("Test overridden toString method")
    void testOverriddenToString() {
        String toString = fullWorker.toString();
        
        assertTrue(toString.contains("Worker{"));
        assertTrue(toString.contains("ID='W001'"));
        assertTrue(toString.contains("firstName='Alice'"));
        assertTrue(toString.contains("hourlyPayRate=25.5"));
    }
    
    @Test
    @DisplayName("Test overridden equals method")
    void testOverriddenEquals() {
        Worker sameWorker = new Worker("Alice", "Johnson", "W001", "Ms.", 1990, 25.50);
        Worker differentWorker = new Worker("Bob", "Smith", "W002", "Mr.", 1985, 20.0);
        
        assertEquals(fullWorker, sameWorker);
        assertNotEquals(fullWorker, differentWorker);
        assertNotEquals(fullWorker, null);
        
        // Test that Worker doesn't equal Person with same person data
        Person person = new Person("Alice", "Johnson", "W001", "Ms.", 1990);
        assertNotEquals(fullWorker, person);
    }
    
    @Test
    @DisplayName("Test instanceof relationships")
    void testInstanceofRelationships() {
        assertTrue(fullWorker instanceof Person);
        assertTrue(fullWorker instanceof Worker);
        
        Person person = new Person("Test", "User", "P001");
        assertTrue(person instanceof Person);
        assertFalse(person instanceof Worker);
    }
    
    @Test
    @DisplayName("Test constructor with negative hourly rate")
    void testConstructorWithNegativeRate() {
        Worker negativeRateWorker = new Worker("Test", "User", "T001", "Mr.", 1990, -10.0);
        assertEquals(0.0, negativeRateWorker.getHourlyPayRate()); // Should be converted to 0
    }
    
    @Test
    @DisplayName("Test edge cases for calculateWeeklyPay")
    void testCalculateWeeklyPayEdgeCases() {
        // Test exactly 40 hours (boundary case)
        double expected = 40 * 25.50;
        assertEquals(expected, fullWorker.calculateWeeklyPay(40), 0.01);
        
        // Test just over 40 hours
        double regularPay = 40 * 25.50;
        double overtimePay = 0.1 * 25.50 * 1.5;
        expected = regularPay + overtimePay;
        assertEquals(expected, fullWorker.calculateWeeklyPay(40.1), 0.01);
        
        // Test with zero hourly rate
        assertEquals(0.0, defaultWorker.calculateWeeklyPay(40), 0.01);
    }
}