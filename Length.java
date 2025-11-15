import java.util.*;
public class Length {

    public static int length(String s) {
        int i=0;
        try {
            return (length(s.substring(++i))) + 1;
        }catch(Exception e) {
            return 0;
        }
    }

    public static void main(String [] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter string: ");
        String s = sc.nextLine();

        int length = length(s);
        System.out.println(length);
    }
}
