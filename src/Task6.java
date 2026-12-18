import java.util.Scanner;

public class Task6 {
    static void hanoi(int n, char from, char to, char temp, int[] calls){
        if (n ==0){
            return;
        }
        calls[0]++;
        hanoi(n - 1, from, temp, to, calls);
        System.out.println("disk " + n + ": " + from + " -> " + to);
        hanoi(n - 1, temp, to, from, calls);
    }
    public static void main(String[] args){
        Scanner sc =new Scanner(System.in);
        int n = sc.nextInt();

        int[] calls ={0};
        hanoi(n,'A', 'C', 'B', calls);
        System.out.println(calls[0]);
    }
}