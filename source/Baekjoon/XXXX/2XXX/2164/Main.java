import java.io.*;
import java.util.*;

public class Main {
    public static void main(String[] args) throws Exception {
        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));

        int n = Integer.parseInt(br.readLine());
        if (n==1) {
            System.out.print(1);
            return;
        }
        System.out.print(2 * (n - 1 - Integer.highestOneBit(n-1)) + 2); // System.out.print(2 * (n - (int) Math.pow(2, (Math.ceil(Math.log(n) / Math.log(2)) - 1))));
    }
}