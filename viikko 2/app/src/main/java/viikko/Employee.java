package viikko;

public class Employee {
  String name;

  public Employee(String name) {
    this.name = name;
  }

  public double monthlyPay() {
    return 0.0;
  }

  public static void main(String[] args) {
    Employee[] payroll = {
      new SalariedEmployee("A", 4200),
      new SalariedEmployee("B", 3700),
      new HourlyEmployee("C", 12, 70),
      new HourlyEmployee("D", 100, 10)
    };

    double sum = 0.0;

    for (Employee employee : payroll) {
      sum += employee.monthlyPay();
    }

    System.out.println(sum);
  }
}
