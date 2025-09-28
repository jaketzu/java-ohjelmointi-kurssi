package viikko;

import java.util.TreeSet;

public class S3 {
  public static void main(String[] args) {
    TreeSet<Integer> luvut = new TreeSet<>();

    luvut.add(3);
    luvut.add(1);
    luvut.add(2);

    for (Integer luku : luvut) {
      System.out.println(luku);
    }
  }
}
