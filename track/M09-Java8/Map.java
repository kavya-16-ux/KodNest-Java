
import java.util.*;

public class Map {

    public static void main(String[] args) {
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(50);
        marks.add(40);
        marks.add(20);
        marks.add(60);
        System.out.println(marks);//[50, 40, 20, 60]
        marks.stream()
                .map(m -> m + 5)
                .forEach(m -> System.out.println(m));//55 45 25 65
        System.out.println(marks);//[50, 40, 20, 60] // not affect the original array
    }
}
