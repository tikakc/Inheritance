/**
 * SalaryWorker class extends Worker to represent a salaried employee
 * Inherits from Worker but overrides pay calculations for salary-based pay
 * 
 * Requirements: Only has annualSalary field and required method overrides
 */
public class SalaryWorker extends Worker {
    // Single field as per requirements
    private double annualSalary;
    
    /**
     * Default constructor - calls parent constructor and initializes annual salary
     */
    public SalaryWorker() {
        super(); // Call Worker's default constructor
        this.annualSalary = 0.0;
    }
    
    /**
     * Full constructor with all Person and SalaryWorker fields
     * @param firstName First name of the salary worker
     * @param lastName Last name of the salary worker
     * @param ID Unique identifier
     * @param title Title prefix
     * @param YOB Year of birth
     * @param annualSalary Annual salary amount
     */
    public SalaryWorker(String firstName, String lastName, String ID, String title, int YOB,
                       double annualSalary) {
        // Call Worker constructor with 0 hourly rate (not used for salary workers)
        super(firstName, lastName, ID, title, YOB, 0.0);
        this.annualSalary = Math.max(0.0, annualSalary);
    }
    
    /**
     * Constructor with basic Person info and annual salary
     * @param firstName First name of the salary worker
     * @param lastName Last name of the salary worker
     * @param ID Unique identifier
     * @param annualSalary Annual salary amount
     */
    public SalaryWorker(String firstName, String lastName, String ID, double annualSalary) {
        super(firstName, lastName, ID, 0.0); // Call Worker's 4-parameter constructor
        this.annualSalary = Math.max(0.0, annualSalary);
    }
    
    // Getter and Setter for annualSalary
    /**
     * Gets the annual salary
     * @return annualSalary
     */
    public double getAnnualSalary() {
        return annualSalary;
    }
    
    /**
     * Sets the annual salary with validation
     * @param annualSalary Annual salary (must be non-negative)
     */
    public void setAnnualSalary(double annualSalary) {
        if (annualSalary >= 0.0) {
            this.annualSalary = annualSalary;
        }
    }
    
    /**
     * REQUIRED OVERRIDE: Calculates weekly pay for salary workers
     * Note: hoursWorked parameter is retained for polymorphism but not used
     * Takes annualSalary and divides by 52 to get weekly pay
     * @param hoursWorked Not used for salary workers (retained for polymorphism)
     * @return Weekly salary amount (annual salary / 52)
     */
    @Override
    public double calculateWeeklyPay(double hoursWorked) {
        return annualSalary / 52.0;
    }
    
    /**
     * REQUIRED OVERRIDE: Displays weekly pay for salary workers
     * Should indicate that the weekly pay is a fraction of the yearly salary
     * @param hoursWorked Not used for salary workers (retained for polymorphism)
     */
    @Override
    public void displayWeeklyPay(double hoursWorked) {
        double weeklyPay = calculateWeeklyPay(hoursWorked);
        System.out.printf("Pay for %s:%n", formalName());
        System.out.printf("  Salary Worker - Weekly pay is a fraction of yearly salary%n");
        System.out.printf("  Annual salary: $%.2f%n", annualSalary);
        System.out.printf("  Weekly pay: $%.2f (Annual salary / 52 weeks)%n", weeklyPay);
        System.out.printf("  Hours worked: %.1f (does not affect salary pay)%n", hoursWorked);
        System.out.println();
    }
    
    /**
     * REQUIRED: Overridden toCSV method to include salary worker data
     * @return CSV string with Person, Worker, and SalaryWorker data
     */
    @Override
    public String toCSV() {
        // Get Person CSV (skip Worker's hourlyPayRate since it's not relevant for salary workers)
        String personCSV = getID() + ", " + getFirstName() + ", " + getLastName() + 
                          ", " + getTitle() + ", " + getYOB();
        return personCSV + ", " + annualSalary;
    }
    
    /**
     * REQUIRED: Overridden toJSON method to include salary worker data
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
                "  \"annualSalary\": " + annualSalary + "\n" +
                "}";
    }
    
    /**
     * REQUIRED: Overridden toXML method to include salary worker data
     * @return XML formatted string
     */
    @Override
    public String toXML() {
        return "<SalaryWorker>\n" +
                "  <ID>" + getID() + "</ID>\n" +
                "  <firstName>" + getFirstName() + "</firstName>\n" +
                "  <lastName>" + getLastName() + "</lastName>\n" +
                "  <title>" + getTitle() + "</title>\n" +
                "  <YOB>" + getYOB() + "</YOB>\n" +
                "  <annualSalary>" + annualSalary + "</annualSalary>\n" +
                "</SalaryWorker>";
    }
    
    /**
     * String representation of the salary worker object
     * @return String representation showing all field values
     */
    @Override
    public String toString() {
        return "SalaryWorker{" +
                "ID='" + getID() + '\'' +
                ", firstName='" + getFirstName() + '\'' +
                ", lastName='" + getLastName() + '\'' +
                ", title='" + getTitle() + '\'' +
                ", YOB=" + getYOB() +
                ", annualSalary=" + annualSalary +
                '}';
    }
    
    /**
     * Checks equality with another SalaryWorker object
     * @param obj Object to compare with
     * @return true if equal, false otherwise
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        if (!super.equals(obj)) return false; // Check Worker equality first
        
        SalaryWorker that = (SalaryWorker) obj;
        
        return Double.compare(that.annualSalary, annualSalary) == 0;
    }
}