package viikko;

import java.util.ArrayList;
import java.util.List;

public class L6 {
  public static void main(String[] args) {
    List<Integer> arvot = new ArrayList<>();

    arvot.add(1);
    arvot.add(2);
    arvot.add(3);

    for (int i = 0; i < arvot.size(); i++) {
      System.out.println(arvot.get(i));
    }

    for (Integer arvo : arvot) {
      System.out.println(arvo);
    }
  }
}
