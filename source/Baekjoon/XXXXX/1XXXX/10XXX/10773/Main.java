import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        Stack<Integer> paper = new Stack<>();
        int r = 0,n = Integer.parseInt(br.readLine());
        for (int i = 0; i < n; i++) {
            int v = Integer.parseInt(br.readLine());
            if (v == 0) paper.pop();
            else paper.add(v);
        }
        for (int i : paper) {
            r += i;
        }
        System.out.print(r);
    }
}