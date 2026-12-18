import java.util.Scanner;

public class Task2 {
    static int BiggieSan(int[] arr, int index, int[] calls){
        calls[0]++;

        if (index == arr.length - 1){
            return arr[index];
        }
        int max = BiggieSan(arr, index + 1, calls);
        if (arr[index] > max){
            return arr[index];
        }
        return max;
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++){
            arr[i] = sc.nextInt();
        }
        int[] calls = {0};
        int res = BiggieSan(arr, 0, calls);
        System.out.println(res);
        System.out.println(calls[0]);
    }

}
