
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Scanner;

class P7 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LinkedHashMap<Integer, String> students = new LinkedHashMap<Integer, String>();
        students.put(sc.nextInt(), sc.next());
        students.put(sc.nextInt(), sc.next());
        for (Map.Entry<Integer, String> e : students.entrySet()) {
            System.out.println(e.getKey() + " " + e.getValue());
        }
    }
}
