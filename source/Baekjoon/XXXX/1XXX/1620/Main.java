import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st = new StringTokenizer(br.readLine());

        int n = Integer.parseInt(st.nextToken());
        int m = Integer.parseInt(st.nextToken());

        String[] idx = new String[n + 1];
        Map<String, Integer> nm = new HashMap<>(n);

        for (int i = 1; i <= n; i++) {
            String name = br.readLine();
            idx[i] = name;
            nm.put(name, i);
        }

        for (int i = 0; i < m; i++) {
            String query = br.readLine();
            if (Character.isDigit(query.charAt(0))) {
                int id = Integer.parseInt(query);
                sb.append(idx[id]).append('\n');
            } else {
                sb.append(nm.get(query)).append('\n');
            }
        }
        System.out.print(sb);
    }
}
