package viikko;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class C2 {
  public static void main(String[] args) {
    Set<String> sanat = new HashSet<>();

    Scanner scanner = new Scanner(System.in);
    String input = "";
    while (true) {
      System.out.print("Anna sana: ");
      input = scanner.nextLine();

      if (!input.equalsIgnoreCase("stop")) sanat.add(input);
      else break;
    }

    scanner.close();

    System.out.println(sanat.size());
  }
}
