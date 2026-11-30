import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringBuilder sb = new StringBuilder();

        while (true) {
            String l = br.readLine();
            if (l.length() == 1 && l.charAt(0) == '.') break;
            Stack<Character> s = new Stack<>();
            boolean is_valid = true;
            for (char v : l.toCharArray()) {
                switch (v) {
                    case '(': {
                        s.add((char) 0);
                        break;
                    }
                    case '[': {
                        s.add((char) 1);
                        break;
                    }
                    case ')': {
                        if (s.isEmpty()) {
                            is_valid = false;
                            break;
                        }
                        if (s.peek() == (char) 0) s.pop();
                        else is_valid = false;
                        break;
                    }
                    case ']': {
                        if (s.isEmpty()) {
                            is_valid = false;
                            break;
                        }
                        if (s.peek() == (char) 1) s.pop();
                        else is_valid = false;
                        break;
                    }
                    default: {}
                }
            }
            sb.append(!is_valid || !s.isEmpty() ? "no" : "yes").append('\n');
        }
        System.out.print(sb);
    }
}