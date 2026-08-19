package creational;
//insted of creating new obj it clones the objs
interface Shape extends Cloneable {
    Shape clone();
    void draw();
}
class Circle implements Shape {
    public int radius;

    public Circle(int radius) {
        this.radius = radius;
    }

    @Override
    public Shape clone() {
        return new Circle(this.radius); // copy data
    }

    @Override
    public void draw() {
        System.out.println("Circle with radius: " + radius);
    }
}

public class prototype {
    public static void main(String[] args) {
        Circle original = new Circle(5);
        original.draw();

        Circle copy = (Circle) original.clone();
        copy.draw();
    }
}