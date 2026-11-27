import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuffer sb = new StringBuffer();
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n, m, c = 0;
        Set<String> s = new HashSet<>();
        List<String> nm = new ArrayList<>();
        n = Integer.parseInt(st.nextToken());
        m = Integer.parseInt(st.nextToken());
        for (int i = 0; i < n; i++) {
            s.add(br.readLine());
        }
        for (int i = 0; i < m; i++) {
            String v = br.readLine();
            if (s.contains(v)) {
                c++;
                nm.add(v);
            }
        }
        nm.sort(null);
        for (String v : nm) {
            sb.append(v + '\n');
        }
        System.out.print(c + "" + '\n' + sb.toString());
    }
}