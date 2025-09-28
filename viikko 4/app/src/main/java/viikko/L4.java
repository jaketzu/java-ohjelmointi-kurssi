package viikko;

import java.util.ArrayList;
import java.util.List;

public class L4 {
  public static void main(String[] args) {
    List<String> kirjaimet = new ArrayList<>();

    kirjaimet.add("A");
    kirjaimet.add("B");
    kirjaimet.add("C");

    kirjaimet.remove("B");

    for (String kirjain : kirjaimet) {
      System.out.println(kirjain);
    }
  }
}
