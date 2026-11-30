import java.io.*;
import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        int r = 0;
        int[] a = new int[n - 1];
        int tmp = Integer.parseInt(br.readLine());
        for (int i = 0; i < n - 1; i++) {
            int v = Integer.parseInt(br.readLine());
            a[i] = Math.abs(tmp - v);
            tmp = v;
        }
        tmp = a[0];
        for (int i = 1; i < n - 1; i++) {
            tmp = (int)gcd(tmp, a[i]);
        }
        for (int v : a) {
            if (v != tmp) {
                r += v / tmp - 1;
            }
        }
        System.out.print(r);
    }

    private static long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }
}