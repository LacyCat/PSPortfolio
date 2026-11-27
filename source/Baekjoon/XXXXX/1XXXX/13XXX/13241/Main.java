import java.io.*;
import java.util.*;

public class Main {
    // 1934 비슷
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());


        System.out.print(lcm(Integer.parseInt(st.nextToken()), Integer.parseInt(st.nextToken())));
    }

    private static long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }
    private static long lcm(long a, long b) {
        return (a*b)/gcd(a,b);
    }
}