package payroll;

abstract class Employee {
    protected int employeeId;
    protected double salary;

    public Employee(int employeeId, double salary) {
        this.employeeId = employeeId;
        this.salary = salary;
    }

    public abstract double calculateSalary();
}


