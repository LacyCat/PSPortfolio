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
            st = new StringTokenizer(br.readLine());
            String act = st.nextToken();
            switch (act) {
                case "push": {
                    q.addLast(Integer.parseInt(st.nextToken()));
                    break;
                }
                case "pop": {
                    sb.append(q.isEmpty() ? -1 : q.pollFirst()).append('\n');
                    break;
                }
                case "size": {
                    sb.append(q.size()).append('\n');
                    break;
                }
                case "empty": {
                    sb.append(q.isEmpty() ? 1 : 0).append('\n');
                    break;
                }
                case "front": {
                    if (q.isEmpty()) sb.append("-1" + '\n');
                    else {
                        sb.append(q.peekFirst()).append('\n');
                    }
                    break;
                }
                case "back": {
                    if (q.isEmpty()) sb.append("-1" + '\n');
                    else {
                        sb.append(q.peekLast()).append('\n');
                    }
                    break;
                }
            }
        }
        System.out.print(sb);
    }
}