
import java.util.Scanner;

@FunctionalInterface
interface prg {

    void display(int a);
}

public class P1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        prg p = (a) -> System.out.println("Display a :" + a);
        p.display(sc.nextInt());
    }
}
