package viikko;

public class BankAccount {
  String accountNumber;
  double balance;

  public BankAccount(String accountNumber, double initialBalance) {
    this.accountNumber = accountNumber;
    this.balance = initialBalance >= 0 ? initialBalance : 0;
  }

  public void deposit(double amount) {
    if (amount < 0) {
      return;
    }

    this.balance += amount;
  }

  public void withdraw(double amount) {
    if (amount < 0 || amount > this.balance) {
      return;
    }

    this.balance -= amount;
  }

  @Override
  public String toString() {
    return "BankAccount{accountNumber='" + this.accountNumber + "',balance=" + this.balance + "}";
  }

  @Override
  public boolean equals(Object o) {
    if (!(o instanceof BankAccount)) return false;

    BankAccount ba = (BankAccount) o;

    return this.accountNumber == ba.accountNumber;
  }

  public static void main(String[] args) {
    BankAccount ba1 = new BankAccount("1", 100);
    BankAccount ba2 = new BankAccount("2", -1);

    System.err.println(ba1);
    System.out.println(ba2);

    System.out.println(ba1.equals(ba2));
    System.out.println(ba1.equals(ba1));

    ba1.withdraw(101);
    System.out.println(ba1);

    ba1.withdraw(90);
    System.out.println(ba1);

    ba1.deposit(990);
    System.out.println(ba1);

    ba2.deposit(-100);
    System.out.println(ba2);
  }
}
