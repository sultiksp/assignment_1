import java.util.Scanner;

public class Task4{
    static long G(int n, long p, long q, int[] calls){
        calls[0]++;
        if (n == 0){
            return p;
        }
        if (n == 1){
            return q;
        }
        return G(n - 1, p, q, calls) + G(n - 2, p, q, calls);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        long p = sc.nextLong();
        long q = sc.nextLong();
        int n = sc.nextInt();
        int[] calls = {0};
        long res = G(n, p, q, calls);
        System.out.println(res + " (calls: " + calls[0] + ")");
    }
}
