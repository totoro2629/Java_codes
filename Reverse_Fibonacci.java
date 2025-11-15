import java.util.*;
public class Reverse_Fibonacci {

    public static void fibo(int n,int a,int b) {
        if(n>0){
            fibo(n-1,b,a+b);
            System.out.print(a+", ");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the length of the fibonacci sequence: ");
        int n = sc.nextInt();
        int a = 0, b = 1;
        fibo(n,a,b);
    }
}
