import java.util.*;
public class ReverseLL_2 {
    public static Node reverse(Node head) {
        if (head == null || head.next == null) return head;
        Node revHead = reverse(head.next);
        head.next.next = head;
        head.next = null;
        return revHead;
    }

    public static void printList(Node head) {
        while (head != null) {
            System.out.print(head.data + " ");
            head = head.next;
        }
    }

    public static void main(String[] args) {
        int n;
        Scanner sc = new Scanner(System.in);
        System.out.println("enter the size of the list");
        n = sc.nextInt();
        System.out.println("enter the first element of the list");
        Node head = new Node(sc.nextInt());
        Node tail = head;
        System.out.println("enter rest of the elements in the list");
        for (int i = 1; i < n; i++) {
            tail.next = new Node(sc.nextInt());
            tail = tail.next;
        }
        head = reverse(head);
        printList(head);
    }
}
