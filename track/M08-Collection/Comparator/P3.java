
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

class DescendingOrder implements Comparator<Integer> {

    public int compare(Integer a, Integer b) {
        // TODO: compare b with a to reverse natural order
        return Integer.compare(b, a);
    }
}

class P3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> numbers = new ArrayList<Integer>();
        numbers.add(sc.nextInt());
        numbers.add(sc.nextInt());
        numbers.add(sc.nextInt());
        // TODO: sort using new DescendingOrder()
        Collections.sort(numbers, new DescendingOrder());
        // TODO: print numbers
        System.out.println(numbers);
    }
}
