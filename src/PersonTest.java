import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

/**
 * JUnit test suite for Person class
 * Tests all constructors, methods, and edge cases
 */
@DisplayName("Person Class Tests")
public class PersonTest {
    
    private Person defaultPerson;
    private Person fullPerson;
    private Person basicPerson;
    
    @BeforeEach
    void setUp() {
        defaultPerson = new Person();
        fullPerson = new Person("John", "Doe", "P001", "Mr.", 1985);
        basicPerson = new Person("Jane", "Smith", "P002");
    }
    
    @Test
    @DisplayName("Test default constructor")
    void testDefaultConstructor() {
        assertEquals("", defaultPerson.getFirstName());
        assertEquals("", defaultPerson.getLastName());
        assertEquals("", defaultPerson.getID());
        assertEquals("", defaultPerson.getTitle());
        assertEquals(1940, defaultPerson.getYOB());
    }
    
    @Test
    @DisplayName("Test full constructor")
    void testFullConstructor() {
        assertEquals("John", fullPerson.getFirstName());
        assertEquals("Doe", fullPerson.getLastName());
        assertEquals("P001", fullPerson.getID());
        assertEquals("Mr.", fullPerson.getTitle());
        assertEquals(1985, fullPerson.getYOB());
    }
    
    @Test
    @DisplayName("Test basic constructor")
    void testBasicConstructor() {
        assertEquals("Jane", basicPerson.getFirstName());
        assertEquals("Smith", basicPerson.getLastName());
        assertEquals("P002", basicPerson.getID());
        assertEquals("", basicPerson.getTitle());
        assertEquals(1940, basicPerson.getYOB());
    }
    
    @Test
    @DisplayName("Test constructor with null values")
    void testConstructorWithNullValues() {
        Person nullPerson = new Person(null, null, null, null, 1990);
        assertEquals("", nullPerson.getFirstName());
        assertEquals("", nullPerson.getLastName());
        assertEquals("", nullPerson.getID());
        assertEquals("", nullPerson.getTitle());
        assertEquals(1990, nullPerson.getYOB());
    }
    
    @Test
    @DisplayName("Test setters with valid values")
    void testSettersWithValidValues() {
        defaultPerson.setFirstName("Alice");
        defaultPerson.setLastName("Johnson");
        defaultPerson.setTitle("Dr.");
        defaultPerson.setYOB(1995);
        
        assertEquals("Alice", defaultPerson.getFirstName());
        assertEquals("Johnson", defaultPerson.getLastName());
        assertEquals("Dr.", defaultPerson.getTitle());
        assertEquals(1995, defaultPerson.getYOB());
    }
    
    @Test
    @DisplayName("Test setters with null values")
    void testSettersWithNullValues() {
        fullPerson.setFirstName(null);
        fullPerson.setLastName(null);
        fullPerson.setTitle(null);
        
        assertEquals("", fullPerson.getFirstName());
        assertEquals("", fullPerson.getLastName());
        assertEquals("", fullPerson.getTitle());
    }
    
    @Test
    @DisplayName("Test YOB validation")
    void testYOBValidation() {
        int originalYOB = fullPerson.getYOB();
        
        // Valid YOB
        fullPerson.setYOB(2000);
        assertEquals(2000, fullPerson.getYOB());
        
        // Invalid YOB (too low)
        fullPerson.setYOB(1939);
        assertEquals(2000, fullPerson.getYOB()); // Should remain unchanged
        
        // Invalid YOB (too high)
        fullPerson.setYOB(2011);
        assertEquals(2000, fullPerson.getYOB()); // Should remain unchanged
        
        // Boundary values
        fullPerson.setYOB(1940);
        assertEquals(1940, fullPerson.getYOB());
        
        fullPerson.setYOB(2010);
        assertEquals(2010, fullPerson.getYOB());
    }
    
    @Test
    @DisplayName("Test fullName method")
    void testFullName() {
        assertEquals("John Doe", fullPerson.fullName());
        assertEquals("Jane Smith", basicPerson.fullName());
        assertEquals(" ", defaultPerson.fullName()); // Empty strings with space
    }
    
    @Test
    @DisplayName("Test formalName method")
    void testFormalName() {
        assertEquals("Mr. John Doe", fullPerson.formalName());
        assertEquals("Jane Smith", basicPerson.formalName()); // No title
        assertEquals(" ", defaultPerson.formalName()); // Empty strings
    }
    
    @Test
    @DisplayName("Test getAge method")
    void testGetAge() {
        // Current year age
        String age = fullPerson.getAge();
        assertNotNull(age);
        assertTrue(Integer.parseInt(age) > 0);
        
        // Specific year age
        assertEquals("15", fullPerson.getAge(2000));
        assertEquals("0", fullPerson.getAge(1985));
    }
    
    @Test
    @DisplayName("Test toCSV method")
    void testToCSV() {
        String expectedCSV = "P001, John, Doe, Mr., 1985";
        assertEquals(expectedCSV, fullPerson.toCSV());
        
        String expectedBasicCSV = "P002, Jane, Smith, , 1940";
        assertEquals(expectedBasicCSV, basicPerson.toCSV());
    }
    
    @Test
    @DisplayName("Test toJSON method")
    void testToJSON() {
        String json = fullPerson.toJSON();
        assertTrue(json.contains("\"ID\": \"P001\""));
        assertTrue(json.contains("\"firstName\": \"John\""));
        assertTrue(json.contains("\"lastName\": \"Doe\""));
        assertTrue(json.contains("\"title\": \"Mr.\""));
        assertTrue(json.contains("\"YOB\": 1985"));
    }
    
    @Test
    @DisplayName("Test toXML method")
    void testToXML() {
        String xml = fullPerson.toXML();
        assertTrue(xml.contains("<Person>"));
        assertTrue(xml.contains("<ID>P001</ID>"));
        assertTrue(xml.contains("<firstName>John</firstName>"));
        assertTrue(xml.contains("<lastName>Doe</lastName>"));
        assertTrue(xml.contains("<title>Mr.</title>"));
        assertTrue(xml.contains("<YOB>1985</YOB>"));
        assertTrue(xml.contains("</Person>"));
    }
    
    @Test
    @DisplayName("Test toString method")
    void testToString() {
        String toString = fullPerson.toString();
        assertTrue(toString.contains("Person{"));
        assertTrue(toString.contains("ID='P001'"));
        assertTrue(toString.contains("firstName='John'"));
        assertTrue(toString.contains("lastName='Doe'"));
        assertTrue(toString.contains("title='Mr.'"));
        assertTrue(toString.contains("YOB=1985"));
    }
    
    @Test
    @DisplayName("Test equals method")
    void testEquals() {
        Person samePerson = new Person("John", "Doe", "P001", "Mr.", 1985);
        Person differentPerson = new Person("Jane", "Smith", "P002", "Ms.", 1990);
        
        // Reflexive
        assertEquals(fullPerson, fullPerson);
        
        // Symmetric
        assertEquals(fullPerson, samePerson);
        assertEquals(samePerson, fullPerson);
        
        // Not equal
        assertNotEquals(fullPerson, differentPerson);
        assertNotEquals(fullPerson, null);
        assertNotEquals(fullPerson, "not a person");
    }
    
    @Test
    @DisplayName("Test edge cases")
    void testEdgeCases() {
        // Empty strings vs null
        Person emptyPerson = new Person("", "", "", "", 1950);
        assertNotNull(emptyPerson.getFirstName());
        assertNotNull(emptyPerson.getLastName());
        assertNotNull(emptyPerson.getID());
        assertNotNull(emptyPerson.getTitle());
        
        // Age calculation edge cases
        assertEquals("0", emptyPerson.getAge(1950));
        assertTrue(Integer.parseInt(emptyPerson.getAge(2050)) > 0);
    }
}
