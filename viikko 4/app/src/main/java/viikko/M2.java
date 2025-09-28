package viikko;

import java.util.HashMap;
import java.util.Map;

public class M2 {
  public static void main(String[] args) {
    Map<String, Integer> parit = new HashMap<>();

    parit.put("A", 1);
    parit.put("B", 2);
    parit.put("C", 3);
    parit.put("D", 4);

    System.out.println(parit.entrySet());
  }
}
