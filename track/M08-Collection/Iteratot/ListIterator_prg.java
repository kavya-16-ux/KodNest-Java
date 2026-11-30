
import java.util.*;

public class ListIterator_prg {

    public static void main(String[] args) {
        ArrayList li = new ArrayList<>();
        li.add(10);
        li.add(20);
        li.add(30);

        ListIterator itr = li.listIterator();
        while (itr.hasNext()) {
            System.out.println(itr.next() + " ");

        }
        System.out.println("Backward");

        while (itr.hasPrevious()) {
            System.out.println(itr.previous() + " ");
        }
    }
}
