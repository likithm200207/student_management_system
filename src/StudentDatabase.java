import java.util.ArrayList;

public class StudentDatabase implements DatabaseOperations {

    private ArrayList<Student> students = new ArrayList<>();

    @Override
    public void addStudent(Student student) {
        students.add(student);
        System.out.println("Student added successfully!\n");
    }

    @Override
    public void viewStudents() {
        if (students.isEmpty()) {
            System.out.println("No student records found.\n");
            return;
        }

        for (Student s : students) {
            s.display();
        }
    }

    @Override
    public void updateStudent(int id, String newCourse, double newMarks) {
        for (Student s : students) {
            if (s.getId() == id) {
                s.setCourse(newCourse);
                s.setMarks(newMarks);
                System.out.println("Record updated successfully!\n");
                return;
            }
        }
        System.out.println("Student not found.\n");
    }

    @Override
    public void deleteStudent(int id) {
        for (Student s : students) {
            if (s.getId() == id) {
                students.remove(s);
                System.out.println("Record deleted successfully!\n");
                return;
            }
        }
        System.out.println("Student not found.\n");
    }
}
