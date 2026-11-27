import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;


        int n = Integer.parseInt(br.readLine());
        int[] a = new int[n];
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            a[i] = Integer.parseInt(st.nextToken());
        }
        Arrays.sort(a);
        int m = Integer.parseInt(br.readLine());
        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < m; i++) {
            int v = Integer.parseInt(st.nextToken());

            sb.append(upperBound(a,v) - lowerBound(a,v)).append(' ');
        }
        System.out.print(sb);
    }

    public static int lowerBound(int[] a, int t) {
        int l = 0;
        int r = a.length;

        while (l < r) {
            int mid = l + (r - l) / 2;
            if (a[mid] < t) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }
        return l;
    }

    public static int upperBound(int[] a, int t) {
        int l = 0;
        int r = a.length;

        while (l < r) {
            int mid = l + (r - l) / 2;
            if (a[mid] <= t) {
                l = mid + 1;
            } else {
                r = mid;
            }
        }
        return l;
    }
}