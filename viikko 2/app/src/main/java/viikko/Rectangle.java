package viikko;

public class Rectangle extends Shape {
  double width, height;

  public Rectangle(double width, double height) {
    this.width = width;
    this.height = height;
  }

  @Override
  public double area() {
    return width * height;
  }

  @Override
  public String toString() {
    return "Rectangle{width=" + this.width + ",height=" + this.height + "}";
  }

  @Override
  public boolean equals(Object o) {
    if (!(o instanceof Rectangle)) return false;

    Rectangle r = (Rectangle) o;

    return this.width == r.width && this.height == r.height;
  }
}
