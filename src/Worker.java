/**
 * Worker class extends Person to represent an hourly employee
 * Inherits all Person properties and adds hourly pay functionality
 * 
 * Requirements: Only has hourlyPayRate field and required methods
 */
public class Worker extends Person {
    // Single field as per requirements
    private double hourlyPayRate;
    
    /**
     * Default constructor - calls parent constructor and initializes hourly pay rate
     */
    public Worker() {
        super(); // Call Person's default constructor
        this.hourlyPayRate = 0.0;
    }
    
    /**
     * Full constructor with all Person fields and hourly pay rate
     * @param firstName First name of the worker
     * @param lastName Last name of the worker
     * @param ID Unique identifier
     * @param title Title prefix
     * @param YOB Year of birth
     * @param hourlyPayRate Hourly wage rate
     */
    public Worker(String firstName, String lastName, String ID, String title, int YOB,
                  double hourlyPayRate) {
        super(firstName, lastName, ID, title, YOB); // Call Person's constructor
        this.hourlyPayRate = Math.max(0.0, hourlyPayRate); // Ensure non-negative
    }
    
    /**
     * Constructor with basic Person info and hourly pay rate
     * @param firstName First name of the worker
     * @param lastName Last name of the worker
     * @param ID Unique identifier
     * @param hourlyPayRate Hourly wage rate
     */
    public Worker(String firstName, String lastName, String ID, double hourlyPayRate) {
        super(firstName, lastName, ID); // Call Person's 3-parameter constructor
        this.hourlyPayRate = Math.max(0.0, hourlyPayRate);
    }
    
    // Getter and Setter for hourlyPayRate
    /**
     * Gets the hourly pay rate
     * @return hourlyPayRate
     */
    public double getHourlyPayRate() {
        return hourlyPayRate;
    }
    
    /**
     * Sets the hourly pay rate with validation
     * @param hourlyPayRate Hourly pay rate (must be non-negative)
     */
    public void setHourlyPayRate(double hourlyPayRate) {
        if (hourlyPayRate >= 0.0) {
            this.hourlyPayRate = hourlyPayRate;
        }
    }
    
    /**
     * REQUIRED METHOD: Calculates weekly pay based on hours worked
     * Hours under 40 are at regular rate, hours above 40 are at time and a half (1.5x)
     * @param hoursWorked Number of hours worked in the week
     * @return Total weekly pay
     */
    public double calculateWeeklyPay(double hoursWorked) {
        if (hoursWorked <= 0) {
            return 0.0;
        }
        
        if (hoursWorked <= 40) {
            // All hours at regular rate
            return hoursWorked * hourlyPayRate;
        } else {
            // 40 hours at regular rate + overtime at 1.5x rate
            double regularPay = 40 * hourlyPayRate;
            double overtimeHours = hoursWorked - 40;
            double overtimePay = overtimeHours * hourlyPayRate * 1.5;
            return regularPay + overtimePay;
        }
    }
    
    /**
     * REQUIRED METHOD: Displays weekly pay breakdown to console
     * Shows regular hours/pay, overtime hours/pay, and total pay
     * @param hoursWorked Number of hours worked in the week
     */
    public void displayWeeklyPay(double hoursWorked) {
        if (hoursWorked <= 0) {
            System.out.printf("%s worked 0 hours - No pay%n", formalName());
            return;
        }
        
        System.out.printf("Pay for %s:%n", formalName());
        
        if (hoursWorked <= 40) {
            // No overtime
            double regularPay = hoursWorked * hourlyPayRate;
            System.out.printf("  Regular hours: %.1f @ $%.2f/hr = $%.2f%n", 
                            hoursWorked, hourlyPayRate, regularPay);
            System.out.printf("  Overtime hours: 0.0 @ $%.2f/hr = $0.00%n", 
                            hourlyPayRate * 1.5);
            System.out.printf("  Total weekly pay: $%.2f%n", regularPay);
        } else {
            // With overtime
            double regularHours = 40.0;
            double overtimeHours = hoursWorked - 40;
            double regularPay = regularHours * hourlyPayRate;
            double overtimePay = overtimeHours * hourlyPayRate * 1.5;
            double totalPay = regularPay + overtimePay;
            
            System.out.printf("  Regular hours: %.1f @ $%.2f/hr = $%.2f%n", 
                            regularHours, hourlyPayRate, regularPay);
            System.out.printf("  Overtime hours: %.1f @ $%.2f/hr = $%.2f%n", 
                            overtimeHours, hourlyPayRate * 1.5, overtimePay);
            System.out.printf("  Total weekly pay: $%.2f%n", totalPay);
        }
        System.out.println();
    }
    
    /**
     * REQUIRED: Overridden toCSV method to include worker data
     * @return CSV string with Person and Worker data
     */
    @Override
    public String toCSV() {
        return super.toCSV() + ", " + hourlyPayRate;
    }
    
    /**
     * REQUIRED: Overridden toJSON method to include worker data
     * @return JSON formatted string
     */
    @Override
    public String toJSON() {
        return "{\n" +
                "  \"ID\": \"" + getID() + "\",\n" +
                "  \"firstName\": \"" + getFirstName() + "\",\n" +
                "  \"lastName\": \"" + getLastName() + "\",\n" +
                "  \"title\": \"" + getTitle() + "\",\n" +
                "  \"YOB\": " + getYOB() + ",\n" +
                "  \"hourlyPayRate\": " + hourlyPayRate + "\n" +
                "}";
    }
    
    /**
     * REQUIRED: Overridden toXML method to include worker data
     * @return XML formatted string
     */
    @Override
    public String toXML() {
        return "<Worker>\n" +
                "  <ID>" + getID() + "</ID>\n" +
                "  <firstName>" + getFirstName() + "</firstName>\n" +
                "  <lastName>" + getLastName() + "</lastName>\n" +
                "  <title>" + getTitle() + "</title>\n" +
                "  <YOB>" + getYOB() + "</YOB>\n" +
                "  <hourlyPayRate>" + hourlyPayRate + "</hourlyPayRate>\n" +
                "</Worker>";
    }
    
    /**
     * String representation of the worker object
     * @return String representation showing all field values
     */
    @Override
    public String toString() {
        return "Worker{" +
                "ID='" + getID() + '\'' +
                ", firstName='" + getFirstName() + '\'' +
                ", lastName='" + getLastName() + '\'' +
                ", title='" + getTitle() + '\'' +
                ", YOB=" + getYOB() +
                ", hourlyPayRate=" + hourlyPayRate +
                '}';
    }
    
    /**
     * Checks equality with another Worker object
     * @param obj Object to compare with
     * @return true if equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        if (!super.equals(obj)) return false; // Check Person equality first
        
        Worker worker = (Worker) obj;
        
        return Double.compare(worker.hourlyPayRate, hourlyPayRate) == 0;
    }
}