package viikko;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class C3 {
  public static void main(String[] args) {
    Map<String, String> puhelinnumerot = new HashMap<>();

    puhelinnumerot.put("Pekka", "0451231231");
    puhelinnumerot.put("Lauri", "0402342342");
    puhelinnumerot.put("Liisa", "0453453453");

    Scanner scanner = new Scanner(System.in);
    String nimiInput = "";
    while (true) {
      System.out.print("Anna nimi: ");
      nimiInput = scanner.nextLine();

      if (!nimiInput.equalsIgnoreCase("stop")) System.out.println(puhelinnumerot.get(nimiInput));
      else break;
    }

    scanner.close();
  }
}
