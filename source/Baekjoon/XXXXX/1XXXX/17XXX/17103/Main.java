import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int t = Integer.parseInt(br.readLine());
        for (int k = 0; k < t; k++) {
            int n = Integer.parseInt(br.readLine());
            int r = 0;
            boolean[] p = new boolean[n];
            Set<Integer> primes = new HashSet<>();
            Arrays.fill(p,true);
            p[0] = false; p[1] = false;
            for (int i = 2; i * i < n; i++) {
                if (p[i]) {
                    for (int j = i * i; j < n; j += i) {
                        p[j] = false;
                    }
                }
            }
            for (int i = 2; i < n; i++) {
                if (p[i]) primes.add(i);
            }
            for (int v : primes) {
                if (v <= n - v && primes.contains(n - v)) {
                    r++;
                }
            }
            sb.append(r + "\n");
        }
        System.out.print(sb);
    }
}