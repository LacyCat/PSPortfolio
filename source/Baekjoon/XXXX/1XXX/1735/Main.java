import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
        StringTokenizer st = new StringTokenizer(br.readLine());

        int a,b,c,d,r,g;
        a = Integer.parseInt(st.nextToken());
        b = Integer.parseInt(st.nextToken());
        st = new StringTokenizer(br.readLine());
        c = Integer.parseInt(st.nextToken());
        d = Integer.parseInt(st.nextToken());

        int bot = (int)lcm(b,d);
        r = ((bot/b)*a)+((bot/d)*c);
        g = (int)gcd(r,bot);
        System.out.print((r/g)+" "+(bot/g));
    }
    private static long gcd(long a, long b) {
        return b == 0 ? a : gcd(b, a % b);
    }
    private static long lcm(long a, long b) {
        return (a*b)/gcd(a,b);
    }
}