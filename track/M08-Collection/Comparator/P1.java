
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

class Student {

    int roll;
    String name;
    double marks;

    Student(int roll, String name, double marks) {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return roll + " " + name + " " + marks;
    }
}

class StringHelper implements Comparator<Student> {

    @Override
    public int compare(Student obj1, Student obj2) {
        return obj1.roll - obj2.roll;
    }

}

public class P1 {

    public static void main(String[] args) {
        Student s1 = new Student(11, "Am", 34.8);
        Student s2 = new Student(13, "Tom", 56.8);
        Student s3 = new Student(12, "Jerry", 78.8);
        ArrayList al = new ArrayList();
        al.add(s1);
        al.add(s2);
        al.add(s3);
        System.out.println("Before sort:" + al);
        StringHelper h = new StringHelper();

        Collections.sort(al, h);
        System.out.println("After sort:" + al);
    }
}
