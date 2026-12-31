package aggregation;

import java.util.ArrayList;

public class Group {
    private final ArrayList<Student> students = new ArrayList<>();

    public void addStudent(Student student) {
        students.add(student);
    }

    public void showStudents() {
        for (Student student : students) {
            System.out.println(student.getName());
        }
    }
}
