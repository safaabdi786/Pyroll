package payroll;

public class Main {
    public static void main(String[] args) {

        Employee emp1 = new FullTimeEmployee(1, 5000);
        Employee emp2 = new partTimeEmployee(2, 2000);

        System.out.println("Full-Time Salary: " + emp1.calculateSalary());
        System.out.println("Part-Time Salary: " + emp2.calculateSalary());
    }
}