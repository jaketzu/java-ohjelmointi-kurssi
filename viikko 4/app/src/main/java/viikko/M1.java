package viikko;

import java.util.HashMap;
import java.util.Map;

public class M1 {
  public static void main(String[] args) {
    Map<String, Integer> parit = new HashMap<>();

    parit.put("A", 1);
    parit.put("B", 2);

    System.out.println(parit.get("A"));
  }
}
