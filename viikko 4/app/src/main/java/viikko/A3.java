package viikko;

import java.util.TreeMap;

public class A3 {
  public static void main(String[] args) {
    TreeMap<Integer, String> parit = new TreeMap<>();

    parit.put(6, "N");
    parit.put(5, "Y");
    parit.put(1, "K");
    parit.put(9, "P");

    System.out.println(parit);
  }
}
