package viikko;

public class HourlyEmployee extends Employee {
  double hourlyRate;
  int hoursPerMonth;

  public HourlyEmployee(String name, double hourlyRate, int hoursPerMonth) {
    super(name);
    this.hourlyRate = hourlyRate;
    this.hoursPerMonth = hoursPerMonth;
  }

  @Override
  public double monthlyPay() {
    return this.hourlyRate * (double) this.hoursPerMonth;
  }

  @Override
  public String toString() {
    return "HourlyEmployee{name='"
        + this.name
        + "',hourlyRate="
        + this.hourlyRate
        + ",hoursPerMonth="
        + this.hoursPerMonth
        + "}";
  }

  @Override
  public boolean equals(Object o) {
    if (!(o instanceof HourlyEmployee)) return false;

    HourlyEmployee he = (HourlyEmployee) o;
    return this.name == he.name;
  }
}
