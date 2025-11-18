public class Student extends Person {
    private String course;
    private double marks;

    public Student(int id, String name, String course, double marks) {
        super(id, name);
        this.course = course;
        this.marks = marks;
    }


    public String getCourse() { return course; }
    public void setCourse(String course) { this.course = course; }

    public double getMarks() { return marks; }
    public void setMarks(double marks) { this.marks = marks; }

    @Override
    public void display() {
        super.display();
        System.out.println("Course: " + course);
        System.out.println("Marks: " + marks);
        System.out.println("-----------");
    }

    public String calculateResult() {
        return marks >= 40 ? "Pass" : "Fail";
    }

    public String calculateResult(double graceMarks) {
        double updatedMarks = marks + graceMarks;
        return updatedMarks >= 40 ? "Pass with Grace" : "Fail";
    }
}
