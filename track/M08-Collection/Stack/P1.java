
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Scanner;

class Main {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        Deque<String> actions = new ArrayDeque<String>();
        for (int i = 0; i < n; i++) {
            actions.push(sc.next());
        }
        while (!actions.isEmpty()) {
            System.out.println(actions.pop());
        }
    }
}
