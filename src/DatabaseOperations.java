public interface DatabaseOperations {
    void addStudent(Student student);
    void viewStudents();
    void updateStudent(int id, String newCourse, double newMarks);
    void deleteStudent(int id);
}
