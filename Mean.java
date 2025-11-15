import java.util.*;
public class Mean {
    public static int mean(int[] arr, int n) {
        if (n == 0) return 0;
        else
        {
            return((arr[n-1])+mean(arr, n-1));
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in the array: ");
        int n = sc.nextInt();
        int[] arr = new int[n];
        System.out.println("Enter the elements in the array: ");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("The mean of the given array is: " + (double)(mean(arr, n)/n));

    }
}
