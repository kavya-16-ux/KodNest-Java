
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

class P4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Deque<String> items = new ArrayDeque<String>();
        // TODO: add two items at the back
        items.addLast(sc.next());//offerLast(sc.next());
        items.addLast(sc.next());//offerLast(sc.next());
        // TODO: print the item removed from the back

        System.out.println(items.removeLast());//pollLast()
    }
}
