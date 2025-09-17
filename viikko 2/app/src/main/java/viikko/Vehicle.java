package viikko;

public class Vehicle {
  protected String brand;
  int mileage;

  public Vehicle(int mileage) {
    this.mileage = mileage;
  }

  public String toString() {
    return "Vehicle{mileage=" + this.mileage + "}";
  }

  public String getBrand() {
    return this.brand;
  }

  public static void main(String[] args) {
    Vehicle[] vehicles = {
      new SportsCar("Ferrari", 30),
      new SportsCar("Bugatti", 6000),
      new Vehicle(9000),
      new Vehicle(0)
    };

    for (Vehicle vehicle : vehicles) {
      System.out.println(vehicle);
      // vehicle.mileage = 0; ??? en ymmärrä tehtävänantoa
    }
  }
}
