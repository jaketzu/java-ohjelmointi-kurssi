package labra1;

public class App {
    static boolean isEven(int n) {
        return n % 2 == 0;
    }

    static String sign(int n) {
        String result = "";
        if (n > 0)
            result = "positiivinen";
        else if (n < 0)
            result = "negatiivinen";
        else
            result = "nolla";

        return result;
    }

    static String describe(int n) {
        StringBuilder sb = new StringBuilder("");

        String sign = sign(n);
        sb.append(sign);

        String even = isEven(n) ? "parillinen" : "pariton";
        sb.append(" " + even);

        return sb.toString();
    }

    static String order2(int a, int b) {
        int[] nums = { a, b };

        if (a < b) {
            nums[0] = b;
            nums[1] = a;
        }

        StringBuilder sb = new StringBuilder("");
        sb.append(nums[0] + "," + nums[1]);
        return sb.toString();
    }

    static String order3(int a, int b, int c) {
        int[] nums = { a, b, c };

        if (nums[0] > nums[2]) {
            nums[0] = c;
            nums[2] = a;
        }

        if (nums[0] > nums[1]) {
            int tempNum = nums[0];
            nums[0] = nums[1];
            nums[1] = tempNum;
        }

        if (nums[1] > nums[2]) {
            int tempNum = nums[1];
            nums[1] = nums[2];
            nums[2] = tempNum;
        }

        StringBuilder sb = new StringBuilder("");
        sb.append(nums[0] + "," + nums[1] + "," + nums[2]);
        return sb.toString();
    }

    static String line(int n, int i) {
        StringBuilder sb = new StringBuilder("");
        sb.append(n + " x " + i + " = " + (n * i) + "\n");
        return sb.toString();
    }

    static String table10(int n) {
        StringBuilder sb = new StringBuilder("");

        for (int i = 1; i < 11; i++) {
            sb.append(line(n, i));
        }

        return sb.toString();
    }

    static boolean check(String s) {
        boolean result = false;

        if (s.equals("java123"))
            result = true;

        return result;
    }

    static String login(String[] tries) {
        String result = "Liian monta yritystä.";

        for (int i = 0; i < 3; i++) {
            if (check(tries[i])) {
                result = "Tervetuloa!";
                break;
            }
        }

        return result;
    }

    static double average(int[] a) {
        double result = Integer.MIN_VALUE;
        if (a.length != 0) {
            int sum = 0;
            for (int num : a)
                sum += num;

            result = sum / a.length;
        }

        return result;
    }

    static int max(int[] a) {
        int result = Integer.MIN_VALUE;
        if (a.length != 0) {
            result = a[0];

            for (int i = 1; i < a.length; i++)
                if (a[i] > result)
                    result = a[i];
        }

        return result;
    }

    public static void main(String[] args) {
    }
}
