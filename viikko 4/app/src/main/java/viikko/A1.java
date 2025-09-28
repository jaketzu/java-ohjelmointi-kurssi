package viikko;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

public class A1 {
  public static void main(String[] args) {
    List<String> kirjaimia = Arrays.asList("b", "a", "c");

    Collections.sort(kirjaimia);

    System.out.println(kirjaimia);
  }
}
