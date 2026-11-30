import java.io.*;
import java.util.*;

public class Main {
    private static boolean[] p = new boolean[246913];
    static {
        Arrays.fill(p,true);
        p[0] = false; p[1] = false;
        for (int i = 2; i * i <= 246912; i++) {
            if (p[i]) {
                for (int j = i * i; j <= 246912; j += i) {
                    p[j] = false;
                }
            }
        }
    }
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();


        while (true) {
            int n = Integer.parseInt(br.readLine());
            if (n == 0) break;
            int r = 0;
            for (int i = n+1; i <= 2*n; i++) {
                if (p[i]) r++;
            }
            sb.append(r + "\n");
        }
        System.out.print(sb);
    }
}