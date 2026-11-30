import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st;

        int n = Integer.parseInt(br.readLine());
        Queue<Integer> a = new ArrayDeque<>(); // 대기열은 Queue 사용
        Stack<Integer> b = new Stack<>();      // 보조 공간은 Stack 사용

        st = new StringTokenizer(br.readLine());
        for (int i = 0; i < n; i++) {
            a.offer(Integer.parseInt(st.nextToken()));
        }

        int c = 1;
        while (true) {
            if (a.isEmpty() && b.isEmpty()) {
                System.out.print("Nice");
                break;
            }
            if (!a.isEmpty() && a.peek() == c) {
                a.poll(); // Queue에서 꺼내기
                c++;
            } else if (!b.isEmpty() && b.peek() == c) {
                b.pop();  // Stack에서 꺼내기
                c++;
            } else {
                if (a.isEmpty()) {
                    System.out.println("Sad");
                    break;
                }
                b.push(a.poll());
            }
        }
    }
}