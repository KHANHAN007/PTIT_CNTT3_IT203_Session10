package Ex01;

import java.util.Scanner;

public class Circle implements Shape {
    private double radius;

    public Circle() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập bán kính hình tròn: ");
        this.radius = sc.nextDouble();
    }

    @Override
    public double getArea() {
        return Math.PI * radius * radius;
    }

    @Override
    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }
}
