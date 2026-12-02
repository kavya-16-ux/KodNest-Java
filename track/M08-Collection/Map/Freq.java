
import java.util.HashMap;
import java.util.Scanner;

class Freq {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String word = sc.next();
        char target = sc.next().charAt(0);
        HashMap<Character, Integer> counts = new HashMap<Character, Integer>();

        for (int i = 0; i < word.length(); i++) {
            char ch = word.charAt(i);
            counts.put(ch, counts.getOrDefault(ch, 0) + 1);
        }

        System.out.println(counts.getOrDefault(target, 0));
    }
}
