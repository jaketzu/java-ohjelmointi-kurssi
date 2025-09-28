package viikko;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

public class A2 {
  public static void main(String[] args) {
    List<String> sanat = new ArrayList<>();

    sanat.add("elefantti");
    sanat.add("orangi");
    sanat.add("papukaija");
    sanat.add("hippo");
    sanat.add("kirahvi");
    sanat.add("leijona");

    Collections.sort(sanat, Comparator.comparingInt(String::length));

    System.out.println(sanat);
  }
}
