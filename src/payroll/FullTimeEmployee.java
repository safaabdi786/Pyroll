package payroll;

class FullTimeEmployee extends Employee implements Taxable, BonusEligible {

        public FullTimeEmployee(int employeeId, double salary) {
            super(employeeId, salary);
        }

    @Override
    public double calculateSalary() {
        return salary + calculateBonus() - calculateTax();
    }

    @Override
    public double calculateTax() {
        return salary * 0.10;
    }

    @Override
    public double calculateBonus() {
        return salary * 0.20;
    }
    public void printDetails() {
        System.out.println("---- Full-Time Employee ----");
        System.out.println("Employee ID: " + employeeId);
        System.out.println("Base Salary: " + salary);
        System.out.println("Bonus: " + calculateBonus());
        System.out.println("Tax: " + calculateTax());
        System.out.println("Final Salary: " + calculateSalary());
    }
    }

