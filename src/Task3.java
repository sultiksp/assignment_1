import java.util.Scanner;

public class Task3 {
    static long FirstMethod(long a, long n, long m, int[] calls){
        calls[0]++;
        if (n == 0){
            return 1 % m;
        }
        long rest = FirstMethod(a, n - 1, m, calls);
        return (a % m) * rest % m;
    }

    static long SecondMethod(long a, long n, long m, int[] calls){
        calls[0]++;
        if (n == 0){
            return 1 % m;
        }
        long half = SecondMethod(a, n / 2, m, calls);
        long res = (half * half) % m;
        if (n % 2 != 0) {
            res = (res * (a % m)) % m;
        }
        return res;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        long a = sc.nextLong();
        long n = sc.nextLong();
        long m = sc.nextLong();

        int[] callsFirst = {0};
        long ansFirst = FirstMethod(a, n, m, callsFirst);

        int[] callsSecond = {0};
        long ansSecond = SecondMethod(a, n, m, callsSecond);

        System.out.println("First: " + ansFirst + " | calls: " + callsFirst[0]);
        System.out.println("Second:   " + ansSecond + " | calls: " + callsSecond[0]);
    }
}
