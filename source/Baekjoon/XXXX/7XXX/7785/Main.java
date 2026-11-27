import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;

        int t = Integer.parseInt(br.readLine());

        Set<String> peo = new HashSet<>();

        for (int i = 0; i < t; i++) {
            st = new StringTokenizer(br.readLine());

            String name = st.nextToken();
            if (Objects.equals(st.nextToken(), "enter")) {
                peo.add(name);
            }
            else {
                peo.remove(name);
            }
        }
        List<String> r = new ArrayList<>(peo);
        r.sort(Collections.reverseOrder());

        for (String name : r) {
            sb.append(name + '\n');
        }

        System.out.print(sb);
    }
}