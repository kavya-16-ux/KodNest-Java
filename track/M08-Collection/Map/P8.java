
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

class P8 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        TreeMap<Integer, Integer> marks = new TreeMap<Integer, Integer>();
        for (int i = 0; i < n; i++) {
            int id = sc.nextInt();
            int mark = sc.nextInt();
            marks.put(id, mark);
        }
        for (Map.Entry<Integer, Integer> e : marks.entrySet()) {
            System.out.println(e.getKey() + " " + e.getValue());
        }
    }
}
