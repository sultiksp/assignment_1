import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Task7{
    static void Combin(int n, int k, int start, List<Integer> current, int[] calls){
        calls[0]++;
        if (current.size() == k){
            System.out.println(current);
            return;
        }
        if (start > n) {
            return;
        }
        current.add(start);
        Combin(n, k, start + 1, current, calls);
        current.remove(current.size() - 1);
        Combin(n, k, start + 1, current, calls);
    }

    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int k = sc.nextInt();

        if (k < 0 || k > n) {
            System.out.println("Invalid k");
            return;
        }
        int[] calls ={0};
        Combin(n, k,1, new ArrayList<>(), calls);
        System.out.println("Calls: " + calls[0]);
    }
}
