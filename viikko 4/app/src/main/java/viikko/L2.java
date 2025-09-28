package viikko;

import java.util.ArrayList;
import java.util.List;

public class L2 {
  public static void main(String[] args) {
    List<Integer> luvut = new ArrayList<>();

    luvut.add(10);
    luvut.add(20);

    for (Integer luku : luvut) {
      System.out.println(luku);
    }
  }
}
