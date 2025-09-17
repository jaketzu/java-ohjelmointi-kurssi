package viikko;

public class Shape {
  public double area() {
    return 0.0;
  }

  public static void main(String[] args) {
    Shape[] shapes = {new Rectangle(15, 2), new Rectangle(2, 3), new Circle(10), new Circle(2)};

    double totalArea = 0;
    for (Shape shape : shapes) {
      totalArea += shape.area();
      System.out.println(shape.toString());
    }

    System.out.println(totalArea);
  }
}
