
@FunctionalInterface
interface prg {

    void display();
}

public class Lambda {

    public static void main(String[] args) {
        prg p = () -> System.out.println("Display");
        p.display();
    }
}
