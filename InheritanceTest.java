import java.util.Date;

public class InheritanceTest {
    public static void main(String[] args) {
        GeometricObject obj1 = new GeometricObject(false);
        System.out.println("Object :");
        obj1.displayInfo();
        Circle c1 = new Circle(3, true);
        System.out.println("Circle :");
        c1.displayInfo();
        Rectangle r1 = new Rectangle(5, 3, true);
        System.out.println("Rectangle :");
        r1.displayInfo();

    }
}

class GeometricObject {
    private boolean color;
    private Date dateCreated;

    public GeometricObject() {
        dateCreated = new Date();
    }

    public GeometricObject(boolean color) {
        this();
        this.color = color;
    }

    public boolean getColor() {
        return color;
    }

    public void setColor(boolean color) {
        this.color = color;
    }

    public void displayInfo() {
        String filled = color ? "filled" : "not filled";
        System.out.println("The color of the object is " + filled + " and it was created on " + dateCreated);
    }

}

class Circle extends GeometricObject {
    private double raduis;

    public Circle(double raduis, boolean color) {
        super(color);
        this.raduis = raduis;
    }

    public double getRaduis() {
        return raduis;
    }

    public void setRaduis(double raduis) {
        this.raduis = raduis;
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("The radius of the circle is " + raduis);
    }
}

class Rectangle extends GeometricObject {
    private float width;
    private float height;

    public Rectangle(float width, float height, boolean color) {
        super(color);
        this.width = width;
        this.height = height;
    }

    public float getwidth() {
        return width;
    }

    public float getHeight() {
        return height;
    }

    public void setWidthAndHeight(float width, float height) {
        this.width = width;
        this.height = height;
    }

    public void displayInfo() {
        super.displayInfo();
        System.out.println("The width of the rectangle is " + width + " and the height is " + height);
    }
}