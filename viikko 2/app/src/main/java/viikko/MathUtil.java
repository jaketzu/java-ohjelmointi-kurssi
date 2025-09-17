package viikko;

public class MathUtil {
  public static int sum(int a, int b) {
    return a + b;
  }

  public static int sum(int a, int b, int c) {
    return a + b + c;
  }

  public static int sum(int[] nums) {
    int total = 0;
    for (int i : nums) {
      total += i;
    }

    return total;
  }

  public static double sum(double[] nums) {
    double total = 0;
    for (double d : nums) {
      total += d;
    }

    return total;
  }

  public static int max(int[] nums) {
    int largest = nums[0];

    for (int i : nums) {
      if (i > largest) largest = i;
    }

    return largest;
  }

  public static int min(int[] nums) {
    int smallest = nums[0];

    for (int i : nums) {
      if (i < smallest) smallest = i;
    }

    return smallest;
  }

  public static void main(String[] args) {
    int[] nums = {3213, -1244, 215, 6126, -2, 0, 4, 20};
    double[] doubles = {-2144.12, 1452.02, 241.40, -3, 44, 20.00};

    System.out.println(sum(nums));
    System.out.println(sum(doubles));
    System.out.println(min(nums));
    System.out.println(max(nums));
  }
}
