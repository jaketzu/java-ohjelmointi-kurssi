package viikko;

public class SportsCar extends Vehicle {
  public SportsCar(String brand, int mileage) {
    super(mileage);
    this.brand = brand;
  }

  @Override
  public String toString() {
    return "SportsCar{brand='" + this.brand + "',mileage=" + this.mileage + "}";
  }
}
