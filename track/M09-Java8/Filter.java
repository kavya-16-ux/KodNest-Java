
import java.util.*;

public class Filter {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> marks = new ArrayList<>();
        System.out.println("Enter the marks of 5 student");
        for (int i = 0; i < 5; i++) {
            marks.add(sc.nextInt());
        }
        marks.stream()
                .filter(m -> m > 50)
                .forEach(m -> System.out.println(m));
    }
}
