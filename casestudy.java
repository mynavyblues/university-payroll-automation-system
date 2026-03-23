// ==========================================================================
// University Payroll Automation System
// This system calculates salaries and taxes for full-time and part-time employees.
// ==========================================================================

// ---- Employee Class (Abstract) ------------------------------------------------
abstract class Employee{ 

    // Encapsulated attributes (private)
    private String name;
    private int id;

    // Constructor to initialize name and id
    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    // Getters for name and id
    public String getName(){
        return this.name;
    }

    public int getid(){
        return this.id;
    }

    // Abstract method to calculate salary (to be overridden by subclasses)
    public abstract double calculateSalary();

    // Method to calculate tax based on salary (shared by all employees)
    public double calculateTax(double salary) {
        if (salary >= 50000) {
            return salary * 0.2; // 20% tax for high earners
        } else if (salary >= 40000) {
            return salary * 0.15; // 15% tax for mid earners
        } else if (salary >= 30000) {
            return salary * 0.1; // 10% tax for low earners
        } else if (salary >= 20000) {
            return salary * 0.05; // 5% tax for very low earners
        } else {
            return 0; // No tax for lowest earners
        }
    }

    // Display employee details along with salary and tax information
    public void displayEmployeeDetails() {
        double salary = calculateSalary();
        double tax = calculateTax(salary);
        double netSalary = salary - tax;

        System.out.println("----- EMPLOYEE DETAILS -----"); 
        System.out.println("Employee Type: " + getClass().getSimpleName()); //gets the name of the class of the onject
        System.out.println("Name: " + this.name);
        System.out.println("ID: " + this.id);
        System.out.println("Gross Salary: " + salary);
        System.out.println("Tax: " + tax);
        System.out.println("Net Salary: " + netSalary);
        
    }
}

// ---- FullTimeEmployee Class ------------------------------------------------
class FullTimeEmployee extends Employee {

    private double monthlySalary;

    // Constructor using super() to initialize name and id, and also initializing monthlySalary
    public FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }

    // Getter for monthlySalary
    public double getMonthlySalary() {
        return this.monthlySalary;
    }

    // Override calculateSalary to return monthly salary for full-time employees
    @Override
    public double calculateSalary() {
        return this.monthlySalary;
    }


    //Override display to have a unique display for full time
    @Override
    public void displayEmployeeDetails(){
        super.displayEmployeeDetails();
        System.out.println("Monthly Salary: " + this.monthlySalary);
    }

}

// ---- PartTimeEmployee Class ------------------------------------------------
class PartTimeEmployee extends Employee {

    private double hourlyRate;
    private int hours;

    // Constructor using super() to initialize name and id, and also initializing hourlyRate and hours
    public PartTimeEmployee(String name, int id, double hourlyRate, int hours) {
        super(name, id);
        this.hourlyRate = hourlyRate;
        this.hours = hours;
    }

    // Getters for hourlyRate and hours
    public double getHourlyRate() {
        return this.hourlyRate;
    }

    public int getHours() {
        return this.hours;
    }

    // Override calculateSalary to return hourly rate multiplied by hours for part-time employees
    @Override
    public double calculateSalary() {
        return this.hourlyRate * this.hours;
    }

    //Override display to have a unique display for full time
    @Override
    public void displayEmployeeDetails(){
        super.displayEmployeeDetails();
        System.out.println("Hours: " + this.hours);
        System.out.println("Hourly Rate: " + this.hourlyRate);
    }
}

// ---- Main Class ------------------------------------------------
public class casestudy {
    public static void main(String[] args) {
        
        // Polymorphism: objects created using the Employee reference type
        Employee[] employees = {
            
            new FullTimeEmployee("Alice", 101, 60000),
            new PartTimeEmployee("Bob", 102, 20, 120),
            new FullTimeEmployee("Charlie", 103, 45000),
            new PartTimeEmployee("Diana", 104, 15, 80)
        };
        
        // Display details for each employee
        for (Employee emp : employees) {
            emp.displayEmployeeDetails();
            System.out.println("---------------------------");
            System.out.println(" ");
        }
    }
}