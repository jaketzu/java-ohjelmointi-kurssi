package viikko;

import java.util.HashMap;
import java.util.Map;

public class M3 {
  public static void main(String[] args) {
    Map<Integer, String> varit = new HashMap<>();

    varit.put(1, "Punainen");
    varit.put(2, "Sininen");

    System.out.println(String.join(" ", varit.values()));
  }
}
