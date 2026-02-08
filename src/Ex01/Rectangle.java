package Ex01;

import java.util.Scanner;

public class Rectangle implements Shape {
    private double width;
    private double height;

    public Rectangle() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhập chiều rộng: ");
        this.width = sc.nextDouble();
        System.out.print("Nhập chiều cao: ");
        this.height = sc.nextDouble();
    }

    @Override
    public double getArea() {
        return width * height;
    }

    @Override
    public double getPerimeter() {
        return 2 * (width + height);
    }
}
