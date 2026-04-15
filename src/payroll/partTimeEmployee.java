package payroll;

class partTimeEmployee  extends Employee implements Taxable {
    public partTimeEmployee(int employeeId, double salary) {
        super(employeeId, salary);
    }

    @Override
    public double calculateSalary() {
        return salary - calculateTax();
    }

    @Override
    public double calculateTax() {
        return salary * 0.05;
    }

    public void printDetails() {
        System.out.println("---- Part-Time Employee ----");
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Base Salary: " + salary);
        System.out.println("Tax: " + calculateTax());
        System.out.println("Final Salary: " + calculateSalary());
    }
}

