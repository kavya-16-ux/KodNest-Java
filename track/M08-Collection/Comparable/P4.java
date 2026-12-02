
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

class Student implements Comparable<Student> {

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

    public int compareTo(Student other) {
        // TODO: compare marks ascending; when equal compare names
        if (this.marks != other.marks) {
            return Integer.compare(this.marks, other.marks);
        }
        return this.name.compareTo(other.name);
    }
}

class P4 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<Student>();
        for (int i = 0; i < 3; i++) {
            students.add(new Student(sc.next(), sc.nextInt()));
        }
        // TODO: sort using natural order and print name + space + marks
        Collections.sort(students);
        for (Student s : students) {
            System.out.println(s);
        }
    }
}
