
import java.util.*;

public class P2 {

    public static void main(String[] args) {
        ArrayList li = new ArrayList();
        li.add(10);
        li.add(40);
        li.add(20);
        li.add(50);
        li.add(30);

        System.out.println("Before sorting...");
        System.out.print(li + " ");

        System.out.println("After sorting..");
        Collections.sort(li);
        System.out.print(li + " ");
        System.out.println("");
        System.out.println("Reverse");
        Collections.reverse(li);
        System.out.print(li + " ");

        System.out.println("");

        System.out.println(Collections.max(li));
        System.out.println(Collections.min(li));

        ArrayList al1 = new ArrayList();
        al1.add("Zo");
        al1.add("pr");
        al1.add("rt");
        al1.add("an");
        System.out.println("Befoe sort");
        System.out.print(al1 + " ");
        System.out.println("After sorting");
        Collections.sort(al1);
        System.out.print(al1 + " ");
    }
}
