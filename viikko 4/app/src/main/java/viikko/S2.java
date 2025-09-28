package viikko;

import java.util.HashSet;
import java.util.Set;

public class S2 {
  public static void main(String[] args) {
    Set<Integer> luvut = new HashSet<>();

    luvut.add(4);
    luvut.add(4);

    for (Integer luku : luvut) {
      System.out.println(luku);
    }
  }
}
