import java.util.ArrayList;
import java.util.List;

abstract class Student extends Person {
    protected double gpa;
    protected List<String> enrolledCourses;

    public Student(String name, String id, String email, String phone, double gpa) {
        super(name, id, email, phone);
        this.gpa = gpa;
        this.enrolledCourses = new ArrayList<>();
    }

    public double getGpa() { return gpa; }
    public void setGpa(double gpa) {
        if (gpa >= 0 && gpa <= 4.0) this.gpa = gpa;
    }

    @Override
    public String getPermissions() {
        return "Access: Student Portal, Library (5 books limit)";
    }

    @Override
    public double calculateFees() {
        return enrolledCourses.size() * 25000;
    }

    public void enrollCourse(String course) {
        if (!enrolledCourses.contains(course)) enrolledCourses.add(course);
    }

    public void viewCourses() {
        System.out.println("Enrolled Courses: " + enrolledCourses);
    }
}
