package Session09;

abstract class Employee {
    public abstract double calculateSalary();
}

class OfficeEmployee extends Employee {
    private double baseSalary;

    public OfficeEmployee(double baseSalary) {
        this.baseSalary = baseSalary;
    }

    public double calculateSalary() {
        return baseSalary;
    }
}

class ProductionEmployee extends Employee {
    private int products;
    private double payPerProduct;

    public ProductionEmployee(int products, double payPerProduct) {
        this.products = products;
        this.payPerProduct = payPerProduct;
    }

    public double calculateSalary() {
        return products * payPerProduct;
    }
}

public class bai5 {
    public static void main(String[] args) {
        Employee[] employees = {
                new OfficeEmployee(10000000),
                new ProductionEmployee(500, 20000)
        };

        double totalSalary = 0;
        for (Employee e : employees) {
            totalSalary += e.calculateSalary();
        }

        System.out.println("Tổng lương: " + totalSalary);
    }
}
