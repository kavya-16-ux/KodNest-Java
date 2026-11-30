
import java.util.ArrayDeque;
import java.util.Queue;
import java.util.Scanner;

class P2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Queue<String> customers = new ArrayDeque<String>();
        // TODO: offer the two input names
        customers.offer(sc.next());
        customers.offer(sc.next());
        // TODO: print the result of two polls
        System.out.println(customers.poll());
        System.out.println(customers.poll());
    }
}
