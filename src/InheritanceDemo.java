import java.util.ArrayList;

/**
 * InheritanceDemo - Main program to demonstrate inheritance with Worker and SalaryWorker
 * 
 * Requirements:
 * 1. Create 3 workers and 3 salaryWorkers and add them to ArrayList<Worker>
 * 2. Simulate 3 weekly pay periods:
 *    - Week 1: 40 hours (normal)
 *    - Week 2: 50 hours (crunch time)
 *    - Week 3: 40 hours (back to normal)
 * 3. Display weekly pay for each worker for each week in tabular format
 */
public class InheritanceDemo {
    
    public static void main(String[] args) {
        System.out.println("=== Inheritance Demonstration: Worker and SalaryWorker Pay Simulation ===\n");
        
        // Create ArrayList to hold all workers (polymorphism)
        ArrayList<Worker> employees = new ArrayList<>();
        
        // Create 3 Worker instances with reasonable hourly rates
        employees.add(new Worker("John", "Smith", "W001", "Mr.", 1985, 18.50));
        employees.add(new Worker("Sarah", "Johnson", "W002", "Ms.", 1990, 22.75));
        employees.add(new Worker("Mike", "Davis", "W003", "Mr.", 1988, 25.00));
        
        // Create 3 SalaryWorker instances with reasonable salaries
        employees.add(new SalaryWorker("Emily", "Brown", "SW001", "Dr.", 1983, 75000.0));
        employees.add(new SalaryWorker("David", "Wilson", "SW002", "Mr.", 1987, 65000.0));
        employees.add(new SalaryWorker("Lisa", "Garcia", "SW003", "Ms.", 1992, 80000.0));
        
        // Display employee roster
        System.out.println("Employee Roster:");
        System.out.println("================");
        for (int i = 0; i < employees.size(); i++) {
            Worker employee = employees.get(i);
            System.out.printf("%d. %s (%s)%n", i + 1, employee.formalName(), 
                            employee.getClass().getSimpleName());
            if (employee instanceof SalaryWorker) {
                SalaryWorker sw = (SalaryWorker) employee;
                System.out.printf("   Annual Salary: $%.2f%n", sw.getAnnualSalary());
            } else {
                System.out.printf("   Hourly Rate: $%.2f/hr%n", employee.getHourlyPayRate());
            }
        }
        System.out.println();
        
        // Simulate 3 weekly pay periods
        double[] weeklyHours = {40.0, 50.0, 40.0}; // Week 1: 40hrs, Week 2: 50hrs, Week 3: 40hrs
        String[] weekDescriptions = {"Normal Week", "Crunch Time", "Back to Normal"};
        
        for (int week = 0; week < 3; week++) {
            System.out.printf("=== WEEK %d: %s (%.1f hours) ===%n", 
                            week + 1, weekDescriptions[week], weeklyHours[week]);
            System.out.println();
            
            // Display detailed pay for each employee
            for (Worker employee : employees) {
                employee.displayWeeklyPay(weeklyHours[week]);
            }
            
            // Display summary table for this week
            displayWeeklySummaryTable(employees, weeklyHours[week], week + 1);
            System.out.println();
        }
        
        // Display overall summary table for all 3 weeks
        displayOverallSummaryTable(employees, weeklyHours);
        
        // Demonstrate polymorphism and inheritance features
        dataFormatOutputs(employees);
    }
    
    /**
     * Displays a summary table for a single week
     */
    private static void displayWeeklySummaryTable(ArrayList<Worker> employees, double hours, int weekNum) {
        System.out.printf("Week %d Summary Table:%n", weekNum);
        System.out.println("┌─────────────────────────────────┬──────────────┬─────────────┬─────────────┐");
        System.out.println("│ Employee                        │ Type         │ Hours       │ Weekly Pay  │");
        System.out.println("├─────────────────────────────────┼──────────────┼─────────────┼─────────────┤");
        
        for (Worker employee : employees) {
            String name = employee.formalName();
            String type = employee instanceof SalaryWorker ? "Salary" : "Hourly";
            double weeklyPay = employee.calculateWeeklyPay(hours);
            
            System.out.printf("│ %-31s │ %-12s │ %11.1f │ $%10.2f │%n",
                            name.length() > 31 ? name.substring(0, 31) : name,
                            type, hours, weeklyPay);
        }
        
        System.out.println("└─────────────────────────────────┴──────────────┴─────────────┴─────────────┘");
    }
    
    /**
     * Displays overall summary table for all 3 weeks
     */
    private static void displayOverallSummaryTable(ArrayList<Worker> employees, double[] weeklyHours) {
        System.out.println("=== OVERALL 3-WEEK SUMMARY ===");
        System.out.println("┌─────────────────────────────────┬──────────────┬─────────────┬─────────────┬─────────────┬─────────────┐");
        System.out.println("│ Employee                        │ Type         │ Week 1 Pay  │ Week 2 Pay  │ Week 3 Pay  │ Total Pay   │");
        System.out.println("├─────────────────────────────────┼──────────────┼─────────────┼─────────────┼─────────────┼─────────────┤");
        
        double grandTotal = 0.0;
        
        for (Worker employee : employees) {
            String name = employee.formalName();
            String type = employee instanceof SalaryWorker ? "Salary" : "Hourly";
            
            double week1Pay = employee.calculateWeeklyPay(weeklyHours[0]);
            double week2Pay = employee.calculateWeeklyPay(weeklyHours[1]);
            double week3Pay = employee.calculateWeeklyPay(weeklyHours[2]);
            double totalPay = week1Pay + week2Pay + week3Pay;
            
            grandTotal += totalPay;
            
            System.out.printf("│ %-31s │ %-12s │ $%10.2f │ $%10.2f │ $%10.2f │ $%10.2f │%n",
                            name.length() > 31 ? name.substring(0, 31) : name,
                            type, week1Pay, week2Pay, week3Pay, totalPay);
        }
        
        System.out.println("├─────────────────────────────────┴──────────────┴─────────────┴─────────────┴─────────────┼─────────────┤");
        System.out.printf("│ GRAND TOTAL FOR ALL EMPLOYEES (3 weeks)                                                   │ $%10.2f │%n", grandTotal);
        System.out.println("└────────────────────────────────────────────────────────────────────────────────────────┴─────────────┘");
        System.out.println();
    }
    
  
    private static void dataFormatOutputs(ArrayList<Worker> employees) {
       
        
        System.out.println("Data format outputs (toCSV, toJSON, toXML):");
        Worker hourlyWorker = employees.get(0); // First worker (hourly)
        Worker salaryWorker = employees.get(3); // First salary worker
        
        System.out.println("   Hourly Worker CSV: " + hourlyWorker.toCSV());
        System.out.println("   Salary Worker CSV: " + salaryWorker.toCSV());
        System.out.println();
        System.out.println("   Hourly Worker JSON:");
        System.out.println("   " + hourlyWorker.toJSON().replace("\n", "\n   "));
        System.out.println();
        System.out.println("   Salary Worker XML:");
        System.out.println("   " + salaryWorker.toXML().replace("\n", "\n   "));
        System.out.println();
        
       
    }
}