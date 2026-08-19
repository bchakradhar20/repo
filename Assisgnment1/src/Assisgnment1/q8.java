
package Assisgnment1;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// 8. Implement the Comparable interface in a class Student to compare by marks.
class Student implements Comparable<Student> {

    int marks;

    Student(int marks) {
        this.marks = marks;
    }

    @Override
    public int compareTo(Student other) {
        return Integer.compare(this.marks, other.marks); // ascending by marks
    }

    @Override
    public String toString() {
        return String.valueOf(marks); 
    }
}

public class q8 { 
    public static void main(String[] args) {
        List<Student> students = List.of(
            new Student(23),
            new Student(45),
            new Student(67),
            new Student(89),
            new Student(99),
            new Student(76),
            new Student(54),
            new Student(33)
        );

        // List.of() is immutable → copy into a mutable list before sorting
        List<Student> sorted = new ArrayList<>(students);
        Collections.sort(sorted); // uses Student.compareTo

        System.out.println("Sorted by marks:");
        System.out.println(sorted); 
    }
}

