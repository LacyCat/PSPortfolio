import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();
        StringTokenizer st;

        int n = Integer.parseInt(br.readLine());
        Deque<Integer> q = new ArrayDeque<>();
        for (int i = 0; i < n; i++) {
            String l = br.readLine();
            switch (l.charAt(0)) {
                case '1': {
                    st = new StringTokenizer(l);
                    st.nextToken();
                    int v = Integer.parseInt(st.nextToken());
                    q.addFirst(v);
                    break;
                }
                case '2': {
                    st = new StringTokenizer(l);
                    st.nextToken();
                    int v = Integer.parseInt(st.nextToken());
                    q.addLast(v);
                    break;
                }
                case '3': {
                    if (q.isEmpty()) sb.append(-1).append('\n');
                    else sb.append(q.pollFirst()).append('\n');
                    break;
                }
                case '4': {
                    if (q.isEmpty()) sb.append(-1).append('\n');
                    else sb.append(q.pollLast()).append('\n');
                    break;
                }
                case '5': {
                    sb.append(q.size()).append('\n');
                    break;
                }
                case '6': {
                    sb.append(q.isEmpty() ? 1 : 0).append('\n');
                    break;
                }
                case '7': {
                    if (q.isEmpty()) sb.append(-1).append('\n');
                    else sb.append(q.peekFirst()).append('\n');
                    break;
                }
                case '8': {
                    if (q.isEmpty()) sb.append(-1).append('\n');
                    else sb.append(q.peekLast()).append('\n');
                    break;
                }
            }
        }
        System.out.print(sb);
    }
}