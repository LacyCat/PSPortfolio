import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n,m;
        int r = 0;
        Set<String> s = new HashSet<>();
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        for (int i = 0; i < n; i++) {
            s.add(br.readLine());
        }
        for (int i = 0; i < m; i++) {
            if (s.contains(br.readLine())) r++;
        }
        System.out.print(r);
    }
}