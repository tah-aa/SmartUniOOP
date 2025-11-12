import java.util.ArrayList;
import java.util.List;

abstract class Faculty extends Person {
    protected double salary;
    protected String department;
    protected List<String> coursesTaught;

    public Faculty(String name, String id, String email, String phone, double salary, String department) {
        super(name, id, email, phone);
        this.salary = salary;
        this.department = department;
        this.coursesTaught = new ArrayList<>();
    }

    public void assignCourse(String course) {
        coursesTaught.add(course);
        System.out.println(name + " assigned to " + course);
    }

    @Override
    public double calculateFees() { return salary; }

    @Override
    public String getPermissions() {
        return "Access: Faculty Portal, Library (20 books limit), Grade Submission";
    }

    public void viewCourses() {
        System.out.println("Courses Taught: " + coursesTaught);
    }
}
