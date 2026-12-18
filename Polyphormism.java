public class Polyphormism {
    public static void main(String[] args) {
        Shape s1 = new Shape();
        System.out.println("Shape area : " + s1.calculatArea());
        Shape c1 = new Circle(3);
        System.out.println("Circle area: " + c1.calculatArea());
        Shape r1 = new Rectangle(5, 7);
        System.out.println("Rectangle area : " + r1.calculatArea());

    }
}

class Shape {
    double calculatArea() {
        return 0;
    }
}

class Circle extends Shape {
    private float radius;

    public Circle(float radius) {
        this.radius = radius;
    }

    @Override
    double calculatArea() {
        return Math.PI * radius * radius;
    }
}

class Rectangle extends Shape {
    private float width;
    private float height;

    public Rectangle(float width, float height) {
        this.width = width;
        this.height = height;
    }

    double calculatArea() {
        return width * height;
    }
}