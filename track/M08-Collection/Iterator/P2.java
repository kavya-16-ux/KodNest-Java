
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

class P2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<String> names = new ArrayList<String>();
        for (int i = 0; i < 3; i++) {
            names.add(sc.next());
        }
        String target = sc.next();
        Iterator<String> it = names.iterator();
        // TODO: traverse using it
        while (it.hasNext()) {
            String tar = it.next();
            if (tar.equals(target)) {
                it.remove();
            }
        }
        // TODO: remove the matching name with it.remove()
        // TODO: print names
        System.out.println(names);
    }
}
