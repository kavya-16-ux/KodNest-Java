
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;

class P9 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        TreeMap<Integer, String> entries = new TreeMap<Integer, String>();
        entries.put(sc.nextInt(), sc.next());
        entries.put(sc.nextInt(), sc.next());
        for (Map.Entry<Integer, String> e : entries.entrySet()) {
            System.out.println(e.getKey() + " " + e.getValue());
        }
    }
}
