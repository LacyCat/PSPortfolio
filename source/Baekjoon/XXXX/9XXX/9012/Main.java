import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        int n = Integer.parseInt(br.readLine());
        for (int i = 0; i < n; i++) {
            String l = br.readLine();
            int d = 0;
            for (char v : l.toCharArray()) {
                if (v == '(') {
                    d++;
                }
                if (v == ')') {
                    d--;
                    if (d < 0) break;
                }
            }
            sb.append(d != 0 ? "NO" : "YES").append('\n');
        }
        System.out.print(sb);
    }
}