package task7.bai2;

public class testTinhDienTich {
    public static void main(String[] args) {
        Rectangle shape = new Rectangle(2, 3);
        System.out.println("S chữ nhật:" + shape.calculateArea());

        Circle circle = new Circle(3);
        System.out.println("S hình tròn:" + circle.calculateArea());
    }
}
