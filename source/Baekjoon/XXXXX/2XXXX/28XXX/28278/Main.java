import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;

        int n = Integer.parseInt(br.readLine());
        Stack<Integer> m = new Stack<>();
        for (int i = 0; i < n; i++) {
            String l = br.readLine();
            switch (l.charAt(0)) {
                case '1': {
                    st = new StringTokenizer(l);
                    st.nextToken();
                    m.add(Integer.parseInt(st.nextToken()));
                    break;
                }
                case '2': {
                    sb.append(!m.isEmpty() ? m.pop() : "-1").append('\n');
                    break;
                }
                case '3': {
                    sb.append(m.size() + "\n");
                    break;
                }
                case '4': {
                    sb.append(m.isEmpty() ? '1' : '0').append('\n');
                    break;
                }
                case '5': {
                    sb.append(!m.isEmpty() ? m.peek() : "-1").append('\n');
                    break;
                }
            }
        }
        System.out.print(sb);
    }
}