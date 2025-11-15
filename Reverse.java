import java.util.*;
public class Reverse {

    public static String reverse(String str) {
        int i=0;
        if(str.isEmpty()) {
            return str;
        }
        else
            return reverse(str.substring(i+1)) + str.charAt(i);
    }

    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a string: ");
        String s = sc.nextLine();
        int i = 0;
        String reversed = reverse(s);
        System.out.println(reversed);
    }

}
