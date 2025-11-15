import java.util.*;
import java.lang.*;
public class DecToBin {

    public static int decToBin(int num, int i)
    {
        if(num == 0)
            return 0;
        else
        {
            return ((((int)Math.pow(10,i)))*(num%2))+decToBin(num/2,++i);
        }
    }



    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int i = 0;

        int bin = decToBin(n,i);
        System.out.println(bin);
    }
}
