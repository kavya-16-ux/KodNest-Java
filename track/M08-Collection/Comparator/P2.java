
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

class Student {

    String name;
    int marks;

    Student(String name, int marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return name + " " + marks;
    }
}

class SortByName implements Comparator<Student> {

    public int compare(Student a, Student b) {
        // TODO: compare the name fields
        return a.name.compareTo(b.name);
    }
}

class P2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<Student>();
        for (int i = 0; i < 3; i++) {
            students.add(new Student(sc.next(), sc.nextInt()));
        }
        // TODO: sort by a SortByName object and print name + marks
        SortByName sn = new SortByName();
        Collections.sort(students, sn);
        for (Student student : students) {
            System.out.println(student);
        }

    }
}
