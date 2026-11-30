import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken()),m = Integer.parseInt(st.nextToken());
        boolean[] a = new boolean[m+1];
        Arrays.fill(a,true);
        a[0] = false; a[1] = false;
        for (int i = 2; i * i <= m; i++) {
            if (a[i]) {
                for (int j = i * i; j <= m; j += i) {
                    a[j] = false;
                }
            }
        }
        for (int i = n; i <= m; i++) {
            if (a[i]) sb.append(i + "\n");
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