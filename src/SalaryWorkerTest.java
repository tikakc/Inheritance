import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit test suite for SalaryWorker class
 * Tests inheritance from Worker and SalaryWorker-specific functionality per requirements
 */
@DisplayName("SalaryWorker Class Tests")
public class SalaryWorkerTest {
    
    private SalaryWorker defaultSalaryWorker;
    private SalaryWorker fullSalaryWorker;
    private SalaryWorker basicSalaryWorker;
    
    @BeforeEach
    void setUp() {
        defaultSalaryWorker = new SalaryWorker();
        fullSalaryWorker = new SalaryWorker("Sarah", "Johnson", "SW001", "Dr.", 1988, 75000.0);
        basicSalaryWorker = new SalaryWorker("Mike", "Davis", "SW002", 65000.0);
    }
    
    @Test
    @DisplayName("Test default constructor")
    void testDefaultConstructor() {
        // Test inherited Person fields
        assertEquals("", defaultSalaryWorker.getFirstName());
        assertEquals("", defaultSalaryWorker.getLastName());
        assertEquals("", defaultSalaryWorker.getID());
        assertEquals("", defaultSalaryWorker.getTitle());
        assertEquals(1940, defaultSalaryWorker.getYOB());
        
        // Test inherited Worker field (should be 0 for salary workers)
        assertEquals(0.0, defaultSalaryWorker.getHourlyPayRate());
        
        // Test SalaryWorker-specific field
        assertEquals(0.0, defaultSalaryWorker.getAnnualSalary());
    }
    
    @Test
    @DisplayName("Test full constructor")
    void testFullConstructor() {
        // Test inherited Person fields
        assertEquals("Sarah", fullSalaryWorker.getFirstName());
        assertEquals("Johnson", fullSalaryWorker.getLastName());
        assertEquals("SW001", fullSalaryWorker.getID());
        assertEquals("Dr.", fullSalaryWorker.getTitle());
        assertEquals(1988, fullSalaryWorker.getYOB());
        
        // Test inherited Worker field (should be 0 for salary workers)
        assertEquals(0.0, fullSalaryWorker.getHourlyPayRate());
        
        // Test SalaryWorker-specific field
        assertEquals(75000.0, fullSalaryWorker.getAnnualSalary());
    }
    
    @Test
    @DisplayName("Test basic constructor")
    void testBasicConstructor() {
        assertEquals("Mike", basicSalaryWorker.getFirstName());
        assertEquals("Davis", basicSalaryWorker.getLastName());
        assertEquals("SW002", basicSalaryWorker.getID());
        assertEquals("", basicSalaryWorker.getTitle()); // Default
        assertEquals(1940, basicSalaryWorker.getYOB()); // Default
        assertEquals(65000.0, basicSalaryWorker.getAnnualSalary());
    }
    
    @Test
    @DisplayName("Test annual salary setter with valid values")
    void testSetAnnualSalaryValid() {
        defaultSalaryWorker.setAnnualSalary(50000.0);
        assertEquals(50000.0, defaultSalaryWorker.getAnnualSalary());
        
        defaultSalaryWorker.setAnnualSalary(0.0);
        assertEquals(0.0, defaultSalaryWorker.getAnnualSalary());
    }
    
    @Test
    @DisplayName("Test annual salary setter with invalid values")
    void testSetAnnualSalaryInvalid() {
        double originalSalary = fullSalaryWorker.getAnnualSalary();
        fullSalaryWorker.setAnnualSalary(-10000.0);
        assertEquals(originalSalary, fullSalaryWorker.getAnnualSalary()); // Should remain unchanged
    }
    
    @Test
    @DisplayName("Test overridden calculateWeeklyPay method")
    void testCalculateWeeklyPayOverride() {
        // Test that hours parameter is ignored and weekly pay is salary/52
        double expectedWeeklyPay = 75000.0 / 52.0;
        
        // Should return same amount regardless of hours worked
        assertEquals(expectedWeeklyPay, fullSalaryWorker.calculateWeeklyPay(0), 0.01);
        assertEquals(expectedWeeklyPay, fullSalaryWorker.calculateWeeklyPay(40), 0.01);
        assertEquals(expectedWeeklyPay, fullSalaryWorker.calculateWeeklyPay(50), 0.01);
        assertEquals(expectedWeeklyPay, fullSalaryWorker.calculateWeeklyPay(80), 0.01);
        
        // Test with zero salary
        assertEquals(0.0, defaultSalaryWorker.calculateWeeklyPay(40), 0.01);
    }
    
    @Test
    @DisplayName("Test overridden displayWeeklyPay method")
    void testDisplayWeeklyPayOverride() {
        // This test ensures the method exists and can be called
        // In a real test environment, you might capture System.out to verify output
        assertDoesNotThrow(() -> fullSalaryWorker.displayWeeklyPay(40));
        assertDoesNotThrow(() -> fullSalaryWorker.displayWeeklyPay(50));
        assertDoesNotThrow(() -> fullSalaryWorker.displayWeeklyPay(0));
    }
    
    @Test
    @DisplayName("Test inherited Person methods")
    void testInheritedPersonMethods() {
        assertEquals("Sarah Johnson", fullSalaryWorker.fullName());
        assertEquals("Dr. Sarah Johnson", fullSalaryWorker.formalName());
        assertNotNull(fullSalaryWorker.getAge());
        
        // Test Person setters work on SalaryWorker
        fullSalaryWorker.setFirstName("Sara");
        assertEquals("Sara", fullSalaryWorker.getFirstName());
    }
    
    @Test
    @DisplayName("Test overridden toCSV method")
    void testOverriddenToCSV() {
        String csv = fullSalaryWorker.toCSV();
        
        // Should include Person fields plus annual salary (but not hourly rate)
        assertTrue(csv.contains("SW001"));
        assertTrue(csv.contains("Sarah"));
        assertTrue(csv.contains("Johnson"));
        assertTrue(csv.contains("Dr."));
        assertTrue(csv.contains("1988"));
        assertTrue(csv.contains("75000.0"));
        
        // Should not contain hourly rate since it's not relevant for salary workers
        assertFalse(csv.contains(", 0.0, 75000.0")); // Should skip the hourly rate
    }
    
    @Test
    @DisplayName("Test overridden toJSON method")
    void testOverriddenToJSON() {
        String json = fullSalaryWorker.toJSON();
        
        // Check Person fields
        assertTrue(json.contains("\"ID\": \"SW001\""));
        assertTrue(json.contains("\"firstName\": \"Sarah\""));
        assertTrue(json.contains("\"lastName\": \"Johnson\""));
        assertTrue(json.contains("\"title\": \"Dr.\""));
        assertTrue(json.contains("\"YOB\": 1988"));
        
        // Check SalaryWorker-specific field
        assertTrue(json.contains("\"annualSalary\": 75000.0"));
        
        // Should not contain hourlyPayRate since it's not relevant
        assertFalse(json.contains("hourlyPayRate"));
    }
    
    @Test
    @DisplayName("Test overridden toXML method")
    void testOverriddenToXML() {
        String xml = fullSalaryWorker.toXML();
        
        assertTrue(xml.contains("<SalaryWorker>"));
        assertTrue(xml.contains("</SalaryWorker>"));
        assertTrue(xml.contains("<ID>SW001</ID>"));
        assertTrue(xml.contains("<firstName>Sarah</firstName>"));
        assertTrue(xml.contains("<lastName>Johnson</lastName>"));
        assertTrue(xml.contains("<annualSalary>75000.0</annualSalary>"));
    }
    
    @Test
    @DisplayName("Test overridden toString method")
    void testOverriddenToString() {
        String toString = fullSalaryWorker.toString();
        
        assertTrue(toString.contains("SalaryWorker{"));
        assertTrue(toString.contains("ID='SW001'"));
        assertTrue(toString.contains("firstName='Sarah'"));
        assertTrue(toString.contains("annualSalary=75000.0"));
    }
    
    @Test
    @DisplayName("Test overridden equals method")
    void testOverriddenEquals() {
        SalaryWorker sameSalaryWorker = new SalaryWorker("Sarah", "Johnson", "SW001", "Dr.", 1988, 75000.0);
        SalaryWorker differentSalaryWorker = new SalaryWorker("Bob", "Smith", "SW003", "Mr.", 1985, 65000.0);
        
        assertEquals(fullSalaryWorker, sameSalaryWorker);
        assertNotEquals(fullSalaryWorker, differentSalaryWorker);
        assertNotEquals(fullSalaryWorker, null);
        
        // Test that SalaryWorker doesn't equal Worker or Person with same basic data
        Worker worker = new Worker("Sarah", "Johnson", "SW001", "Dr.", 1988, 0.0);
        Person person = new Person("Sarah", "Johnson", "SW001", "Dr.", 1988);
        
        assertNotEquals(fullSalaryWorker, worker);
        assertNotEquals(fullSalaryWorker, person);
    }
    
    @Test
    @DisplayName("Test inheritance relationships")
    void testInheritanceRelationships() {
        // SalaryWorker is-a Worker is-a Person
        assertTrue(fullSalaryWorker instanceof Person);
        assertTrue(fullSalaryWorker instanceof Worker);
        assertTrue(fullSalaryWorker instanceof SalaryWorker);
        
        // Other classes are not SalaryWorkers
        Person person = new Person("Test", "User", "P001");
        Worker worker = new Worker("Test", "User", "W001", 25.0);
        
        assertTrue(person instanceof Person);
        assertFalse(person instanceof Worker);
        assertFalse(person instanceof SalaryWorker);
        
        assertTrue(worker instanceof Person);
        assertTrue(worker instanceof Worker);
        assertFalse(worker instanceof SalaryWorker);
    }
    
    @Test
    @DisplayName("Test polymorphism")
    void testPolymorphism() {
        // SalaryWorker can be assigned to Person or Worker references
        Person personRef = fullSalaryWorker;
        Worker workerRef = fullSalaryWorker;
        
        // Can call Person methods
        assertEquals("Sarah Johnson", personRef.fullName());
        
        // Can call Worker methods (overridden versions)
        double weeklyPay = workerRef.calculateWeeklyPay(45.0);
        assertEquals(75000.0 / 52.0, weeklyPay, 0.01);
        
        // toString is overridden at SalaryWorker level (polymorphic behavior)
        assertTrue(personRef.toString().contains("SalaryWorker{"));
        assertTrue(workerRef.toString().contains("SalaryWorker{"));
        
        // Can cast back to SalaryWorker
        if (personRef instanceof SalaryWorker) {
            SalaryWorker salaryRef = (SalaryWorker) personRef;
            assertEquals(75000.0, salaryRef.getAnnualSalary());
        }
    }
    
    @Test
    @DisplayName("Test constructor with negative salary")
    void testConstructorWithNegativeSalary() {
        SalaryWorker negativeSalaryWorker = new SalaryWorker("Test", "User", "T001", "Mr.", 1990, -50000.0);
        assertEquals(0.0, negativeSalaryWorker.getAnnualSalary()); // Should be converted to 0
    }
    
    @Test
    @DisplayName("Test edge cases for calculateWeeklyPay")
    void testCalculateWeeklyPayEdgeCases() {
        // Test with very high salary
        SalaryWorker highSalaryWorker = new SalaryWorker("High", "Earner", "H001", "CEO", 1980, 500000.0);
        assertEquals(500000.0 / 52.0, highSalaryWorker.calculateWeeklyPay(40), 0.01);
        
        // Test with minimum salary
        SalaryWorker minSalaryWorker = new SalaryWorker("Min", "Wage", "M001", 1000.0);
        assertEquals(1000.0 / 52.0, minSalaryWorker.calculateWeeklyPay(40), 0.01);
        
        // Verify hours parameter truly doesn't matter
        assertEquals(fullSalaryWorker.calculateWeeklyPay(1), fullSalaryWorker.calculateWeeklyPay(100), 0.01);
    }
}