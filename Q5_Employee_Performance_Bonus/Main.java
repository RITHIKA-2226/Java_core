import java.util.Scanner;

class Employee {
    protected String employeeName;

    public Employee(String employeeName) {
        this.employeeName = employeeName;
    }

    public double calculateBonus() {
        return 0.0;
    }

    public double calculateBonus(double amount) {
        return 0.0;
    }
}

class TechnicalEmployee extends Employee {
    private double basicSalary;
    private int rating;

    public TechnicalEmployee(String employeeName, double basicSalary, int rating) {
        super(employeeName);
        this.basicSalary = basicSalary;
        this.rating = rating;
    }

    @Override
    public double calculateBonus() {
        return basicSalary * rating * 2.0 / 100.0;
    }

    public double calculateBonus(double salary, int employeeRating) {
        return salary * employeeRating * 2.0 / 100.0;
    }
}

class SalesEmployee extends Employee {
    private double salesAmount;

    public SalesEmployee(String employeeName, double salesAmount) {
        super(employeeName);
        this.salesAmount = salesAmount;
    }

    @Override
    public double calculateBonus() {
        return salesAmount * 3.0 / 100.0;
    }

    @Override
    public double calculateBonus(double amount) {
        return amount * 3.0 / 100.0;
    }
}

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int employeeType = sc.nextInt();
        String employeeName = sc.next();

        Employee emp;
        double baseAmount;
        if (employeeType == 1) {
            double basicSalary = sc.nextDouble();
            int rating = sc.nextInt();
            emp = new TechnicalEmployee(employeeName, basicSalary, rating);
            baseAmount = basicSalary;
        } else {
            double salesAmount = sc.nextDouble();
            emp = new SalesEmployee(employeeName, salesAmount);
            baseAmount = salesAmount;
        }

        double bonus = emp.calculateBonus();
        double totalEarnings = baseAmount + bonus;

        System.out.println("Employee Name: " + emp.employeeName);
        System.out.printf("Bonus: %.2f%n", bonus);
        System.out.printf("Total Earnings: %.2f%n", totalEarnings);
        sc.close();
    }
}
