package viikko;

public class Person {
  String name;
  int age;

  public Person(String name) {
    this.name = name;
    this.age = 0;
  }

  public Person(String name, int age) {
    this.name = name;
    this.age = age;
  }

  public int birthday() {
    this.age++;
    return this.age;
  }

  @Override
  public String toString() {
    return "Person{name='" + this.name + "',age=" + this.age + "}";
  }

  @Override
  public boolean equals(Object o) {
    if (!(o instanceof Person)) return false;

    Person p = (Person) o;

    return this.name == p.name && this.age == p.age;
  }

  public static void main(String[] args) {
    Person[] persons = {new Person("1", 0), new Person("2", 1), new Person("3", 2)};

    for (Person person : persons) {
      person.birthday();
      System.out.println(person);
    }
  }
}
