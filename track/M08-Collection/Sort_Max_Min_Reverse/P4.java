
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class P4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> names = new ArrayList<String>();
        // TODO: add three names
        names.add(sc.next());
        names.add(sc.next());
        names.add(sc.next());
        // TODO: reverse the list and print it
        Collections.reverse(names);
        System.out.println(names);
    }
}
