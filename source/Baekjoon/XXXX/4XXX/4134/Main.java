import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int n = Integer.parseInt(br.readLine());
        long v = 0;
        for (int i = 0; i < n; i++) {
            v = Long.parseLong(br.readLine());
            if (v == 0 || v == 1)  { sb.append(2 + "\n"); continue; }

            while (!isPrime(v)) {
                v++;
            }
            sb.append(v + "\n");
        }
        System.out.print(sb);
    }

    private static boolean isPrime(long n) {
        boolean a = true;
        for (int i = 2; i <= (int) Math.floor(Math.sqrt((double) n)); i++) {
            if (n % i == 0) {
                a = false;
            }
        }
        return a;
    }
}