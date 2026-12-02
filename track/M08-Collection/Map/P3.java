
import java.util.*;

public class P3 {

    public static void main(String[] args) {
        Student s1 = new Student(1, "Anu", 45.7);
        Student s2 = new Student(2, "Smitha", 76.3);
        Student s3 = new Student(3, "Rahul", 89.6);
        HashMap hm = new HashMap<>();
        hm.put(1, s1);
        hm.put(2, s2);
        hm.put(3, s3);
        System.out.println(hm);

        System.out.println("Keys....");
        Set res1 = hm.keySet();
        Iterator it1 = res1.iterator();
        while (it1.hasNext()) {
            System.out.println(it1.next());
        }
        System.out.println("Values....");
        Collection res2 = hm.values();
        Iterator it2 = res2.iterator();
        while (it2.hasNext()) {
            System.out.println(it2.next());
        }
        System.out.println("Both Key and Values....");
        Set res3 = hm.entrySet();
        Iterator it3 = res3.iterator();
        while (it3.hasNext()) {
            System.out.println(it3.next());

        }
        System.out.println(hm.get(1));//1 Anu 45.7
        System.out.println(hm.containsKey(2));//true
        System.out.println(hm.containsKey(10));//false
        System.out.println(hm.get(10));//null

    }
}

class Student {

    int roll;
    String name;
    double marks;

    public Student(int roll, String name, double marks) {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return roll + " " + name + " " + marks;
    }
}
