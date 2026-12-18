import java.util.Scanner;

public class Task1{
    static int DigitsPlus(int n, int b, int[] calls){
        calls[0]++;
        if (n == 0) {
            return 0;
        }
        return n % b + DigitsPlus(n / b, b, calls);
    }

    public static void main(String[] args){
        Scanner sultik = new Scanner(System.in);
        int n = sultik.nextInt();
        int b = sultik.nextInt();
        int[] calls = {0};
        int res = DigitsPlus(n, b, calls);
        System.out.println(res);
        System.out.println(calls[0]);
    }
}
