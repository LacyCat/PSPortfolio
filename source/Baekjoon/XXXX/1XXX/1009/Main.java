import java.io.*;
import java.util.*;

public class Main {
    private static int[][] cycles = {
            {0},
            {1},
            {2, 4, 8, 6},
            {3, 9, 7, 1},
            {4, 6},
            {5},
            {6},
            {7, 9, 3, 1},
            {8, 4, 2, 6},
            {9, 1}
    };

    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;

        int t = Integer.parseInt(br.readLine());
        for (int i = 0; i < t; i++) {
            st = new StringTokenizer(br.readLine());
            int n = Integer.parseInt(st.nextToken());
            int exp = Integer.parseInt(st.nextToken());
            n = n % 10;
            if (n == 6 || n == 5 || n == 1) sb.append(n + "\n");
            else if (n == 0) sb.append("10\n");
            else {
                int[] list = cycles[n];
                sb.append(list[(exp - 1)% list.length]).append('\n');
            }
        }
        System.out.print(sb);
    }
}