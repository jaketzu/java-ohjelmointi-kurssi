package viikko;

public class SalariedEmployee extends Employee {
  double monthlySalary;

  public SalariedEmployee(String name, double monthlySalary) {
    super(name);
    this.monthlySalary = monthlySalary;
  }

  @Override
  public double monthlyPay() {
    return this.monthlySalary;
  }

  @Override
  public String toString() {
    return "SalariedEmployee{name='" + this.name + "',monthlySalary=" + this.monthlySalary + "}";
  }

  @Override
  public boolean equals(Object o) {
    if (!(o instanceof SalariedEmployee)) return false;

    SalariedEmployee se = (SalariedEmployee) o;
    return this.name == se.name;
  }
}
