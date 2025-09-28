package viikko;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class C1 {
  public static void main(String[] args) {
    List<String> opiskelijat = new ArrayList<>();

    Scanner scanner = new Scanner(System.in);
    String input = "";
    while (true) {
      System.out.print("Anna opiskelijan nimi: ");
      input = scanner.nextLine();

      if (!input.equalsIgnoreCase("stop")) opiskelijat.add(input);
      else break;
    }

    scanner.close();

    for (String nimi : opiskelijat) {
      System.out.println(nimi);
    }
  }
}
