
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class P3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Integer> scores = new ArrayList<Integer>();
        // TODO: add three integer scores
        scores.add(sc.nextInt());
        scores.add(sc.nextInt());
        scores.add(sc.nextInt());
        // TODO: sort and print scores
        Collections.sort(scores);
        System.out.println(scores);
    }
}
