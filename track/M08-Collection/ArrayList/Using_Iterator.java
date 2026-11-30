
import java.util.*;

public class Using_Iterator {

    public static void main(String[] args) {
        ArrayList<Integer> al = new ArrayList<>();
        al.add(10);
        al.add(20);
        al.add(10);
        al.add(40);
        System.out.println("");
        System.out.println("Using for loop");
        for (int i = 0; i < al.size(); i++) {
            System.out.println(al.get(i) + " ");
        }
        System.out.println("");
        System.out.println("Using enhance for loop");
        for (Integer x : al) {
            System.out.print(x + " ");
        }
        System.out.println("");
        System.out.println("Using Iterator");

        Iterator<Integer> it = al.iterator();
        while (it.hasNext()) {
            System.out.println(it.next() + " ");
        }
    }
}
