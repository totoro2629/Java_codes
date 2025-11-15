import java.util.*;

public class Distort {

    public static int indices(int a[], int n) {
        HashMap<Integer, Integer> map = new HashMap<>();
        int sum = 0;
        for (int i = 0; i < n; i++) {
            if (map.containsKey(a[i])) {
                sum = sum+i+map.get(a[i]);
            }
            else
                map.put(a[i],i);
        }
        return sum;
    }

    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        n = sc.nextInt();
        int[] arr = new int[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int s = indices(arr, n);
        System.out.println(s);
    }
}
