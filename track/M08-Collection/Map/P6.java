
import java.util.HashMap;
import java.util.Scanner;

class P6 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        HashMap<Integer, String> students = new HashMap<Integer, String>();
        for (int i = 0; i < 2; i++) {
            students.put(sc.nextInt(), sc.next());
        }
        int target = sc.nextInt();
        // TODO: remove target and print size
        students.remove(target);
        System.out.println(students.size());
    }
}
