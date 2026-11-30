
import java.util.PriorityQueue;
import java.util.Scanner;

class PriorityQueue_prg {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        PriorityQueue<Integer> priorities = new PriorityQueue<Integer>();
        // TODO: read and offer three priority values
        priorities.offer(sc.nextInt());
        priorities.offer(sc.nextInt());
        priorities.offer(sc.nextInt());
        // TODO: print three values using poll()
        while (!priorities.isEmpty()) {
            System.out.println(priorities.poll());
        }
    }
}
