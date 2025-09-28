package viikko;

import java.util.ArrayList;
import java.util.List;

public class L1 {
  public static void main(String[] args) {
    List<String> hedelmat = new ArrayList<>();
    hedelmat.add("Omena");

    for (String hedelma : hedelmat) {
      System.out.println(hedelma);
    }
  }
}
