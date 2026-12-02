
import java.util.*;

class Student implements Comparable<Student> {

    int roll;
    String name;
    double marks;

    Student(int roll, String name, double marks) {
        this.roll = roll;
        this.name = name;
        this.marks = marks;
    }

    public int compareTo(Student obj) {
        if (this.name.compareTo(obj.name) > 0) {
            return 1;
        } else if (this.name.compareTo(obj.name) < 0) {
            return -1;
        } else {
            return 0;
        }
        // or @Override
        //  public int compareTo(Student obj){
        //  return this.name.compareTo(obj.name);
        //  }

    }

    @Override
    public String toString() {
        return roll + " " + name + " " + marks;
    }

}

public class P2 {

    public static void main(String[] args) {
        Student s1 = new Student(11, "Ravi", 50.7);
        Student s2 = new Student(13, "Tom", 60.7);
        Student s3 = new Student(12, "Jerry", 64.7);
        ArrayList al = new ArrayList();
        al.add(s1);
        al.add(s2);
        al.add(s3);
        System.out.println("Before sorting:" + al);
        Collections.sort(al);
        System.out.println("After sorting:" + al);

    }
}
