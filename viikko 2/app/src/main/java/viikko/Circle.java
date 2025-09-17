package viikko;

public class Circle extends Shape {
  double radius;

  public Circle(double radius) {
    this.radius = radius;
  }

  @Override
  public double area() {
    return Math.PI * this.radius * this.radius;
  }

  @Override
  public String toString() {
    return "Circle{radius=" + this.radius + "}";
  }

  @Override
  public boolean equals(Object o) {
    if (!(o instanceof Circle)) return false;

    Circle c = (Circle) o;

    return this.radius == c.radius;
  }
}
