import java.util.*;
public class Boulder {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n;
        n = sc.nextInt();
        PriorityQueue<Integer> pq = new PriorityQueue<Integer>(Collections.reverseOrder());
        for (int i = 0; i < n; i++) {
            pq.add(sc.nextInt());
        }
        while (pq.size() > 1) {
            int first = pq.poll();
            int second = pq.poll();
            if (first == second) {
                continue;
            }
            else
                pq.add(first - second);
        }

        if (pq.size() == 1) {
            System.out.println(pq.poll());
        }
        else {
            System.out.println(0);
        }
    }
}
