package Session09;

abstract class Shape {
    public abstract double area();
}

class Circle extends Shape {
    private double r;

    public Circle(double r) {
        this.r = r;
    }

    public Circle(double r, boolean isDiameter) {
        this.r = isDiameter ? r / 2 : r;
    }

    public double area() {
        return Math.PI * r * r;
    }
}

class Rectangle extends Shape {
    private double w, h;

    public Rectangle(double w, double h) {
        this.w = w;
        this.h = h;
    }

    public double area() {
        return w * h;
    }

    public double area(double scale) {
        return w * h * scale;
    }
}

public class bai6 {
    public static void main(String[] args) {
        Shape[] shapes = {
                new Circle(5),
                new Circle(10, true),
                new Rectangle(4, 6)
        };

        double total = 0;
        for (Shape s : shapes) {
            total += s.area();
        }

        System.out.println("Tổng diện tích: " + total);
    }
}
