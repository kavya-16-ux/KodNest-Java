
import java.util.Scanner;

@FunctionalInterface
interface NumberOperation {

    int apply(int number);
}

class P2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();

        // TODO: Write a lambda that doubles the number.
        NumberOperation no = (num) -> 2 * num;
        System.out.println(no.apply(n));
        // TODO: Call apply(n) and print its result.
    }
}
