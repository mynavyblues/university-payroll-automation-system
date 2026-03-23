public class casestudy {
    public static void main(String[] args) {
        
    }
}

//ange
abstract class Employee{ 
    private String name;
    private int id;

    public Employee(String name, int id) {
        this.name = name;
        this.id = id;
    }

    public String getName(){
        return this.name;
    }

    public int getid(){
        return this.id;
    }

    //overridden by subclasses -manio
    public abstract double calculateSalary();

    // tax deduction logic (shared both subclasses)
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

    // display employee details (shared both subclasses) - manio
    public void displayEmployeeDetails() {
        double salary = calculateSalary();
        double tax = calculateTax(salary);
        double netSalary = salary - tax;
        System.out.println("Employee Name: " + this.name);
        System.out.println("Employee ID: " + this.id);
        System.out.println("Gross Salary: " + salary);
        System.out.println("Tax: " + tax);
        System.out.println("Net Salary: " + netSalary);
    }
}
//write here next

// mon

class FullTimeEmployee extends Employee {
    private double monthlySalary;

    public FullTimeEmployee(String name, int id, double monthlySalary) {
        super(name, id);
        this.monthlySalary = monthlySalary;
    }

    public double getMonthlySalary() {
        return monthlySalary;
    }

    @Override
    public double calculateSalary() {
        return this.monthlySalary;
    }

}

class PartTimeEmployee extends Employee {
    private double hourlyRate;
    private int hours;

    public PartTimeEmployee(String name, int id, double hourlyRate, int hours) {
        super(name, id);
        this.hourlyRate = hourlyRate;
        this.hours = hours;
    }

    public double getHourlyRate() {
        return hourlyRate;
    }

    public int getHours() {
        return hours;
    }

    @Override
    public double calculateSalary() {
        return hourlyRate * hours;
    }
//Rob
    public void displayinfo(){

        Employee emp1 = new FullTimeEmployee("Alice", 101, 60000);
        Employee emp2 = new PartTimeEmployee("Bob", 102, 200, 120);
        
        System.out.println("=== Full-Time Employee ===");
        emp1.displayEmployeeDetails();

        System.out.println("\n=== Part-Time Employee ===");
        emp2.displayEmployeeDetails();
        
        Employee[] employees = {emp1, emp2};
        for (Employee emp : employees) {
            emp.displayEmployeeDetails();
            System.out.println("--------------------------");
        }
    }
}






