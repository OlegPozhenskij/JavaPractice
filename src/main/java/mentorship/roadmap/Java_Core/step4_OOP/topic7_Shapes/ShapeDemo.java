package mentorship.roadmap.Java_Core.step4_OOP.topic7_Shapes;

public class ShapeDemo {
    public static void main(String[] args) {
        Shape circle = new Circle(12.4);
        Shape rectangle = new Rectangle(23, 10);

        System.out.println(circle.getArea());
        System.out.println(circle.getPerimeter());

        System.out.println(rectangle.getArea());
        System.out.println(rectangle.getPerimeter());

    }
}
