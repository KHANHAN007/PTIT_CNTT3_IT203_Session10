package Ex01;

public class Main {
    static void main(String[] args) {
        Shape circle = new Circle();
        System.out.println("Diện tích hình tròn: " + circle.getArea());
        System.out.println("Chu vi hình tròn: " + circle.getPerimeter());

        System.out.println();

        Shape rectangle = new Rectangle();
        System.out.println("Diện tích hình chữ nhật: " + rectangle.getArea());
        System.out.println("Chu vi hình chữ nhật: " + rectangle.getPerimeter());
    }
}
