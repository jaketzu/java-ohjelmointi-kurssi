package viikko;

import java.util.HashSet;
import java.util.Set;

public class S1 {
  public static void main(String[] args) {
    Set<String> aurinkorata = new HashSet<>();

    aurinkorata.add("Aurinko");
    aurinkorata.add("Kuu");

    for (String esine : aurinkorata) {
      System.out.println(esine);
    }
  }
}
