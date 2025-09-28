package viikko;

import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class C4 {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    System.out.print("Anna lause: ");
    String inputLause = scanner.nextLine();

    Map<String, Integer> sanat = new HashMap<>();

    String[] inputLauseSplit = inputLause.split(" ");
    for (String sana : inputLauseSplit) {
      if (sanat.get(sana) == null) sanat.put(sana.toLowerCase(), 1);
      else sanat.put(sana.toLowerCase(), sanat.get(sana) + 1);
    }

    System.out.println(sanat.entrySet());

    scanner.close();
  }
}
