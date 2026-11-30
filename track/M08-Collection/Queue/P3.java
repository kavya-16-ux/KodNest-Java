
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

class P3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String urgent = sc.next();
        String regular1 = sc.next();
        String regular2 = sc.next();
        Deque<String> tasks = new ArrayDeque<String>();
        // TODO: add regular tasks at the back
        tasks.addFirst(urgent);
        tasks.addLast(regular1);
        tasks.addLast(regular2);
        // TODO: add urgent at the front
        // TODO: remove from the front and print until empty
        while (!tasks.isEmpty()) {
            System.out.println(tasks.poll());
        }
    }
}
