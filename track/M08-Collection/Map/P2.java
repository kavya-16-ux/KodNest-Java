
import java.util.HashMap;
import java.util.Scanner;

class P2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        HashMap<Integer, String> students = new HashMap<Integer, String>();
        // TODO: read n roll/name pairs using put
        for (int i = 0; i < n; i++) {
            students.put(sc.nextInt(), sc.next());
        }
        int target = sc.nextInt();
        // TODO: print the stored name or NOT FOUND
        if (students.containsKey(target)) {
            System.out.println(students.get(target));
        } else {
            System.out.println("NOT FOUND");
        }
    }
}
