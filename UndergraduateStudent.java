public class UndergraduateStudent extends Student {
    public UndergraduateStudent(String name, String id, String email, String phone, double gpa) {
        super(name, id, email, phone, gpa);
    }

    @Override
    public void register() {
        System.out.println(name + " registered as an Undergraduate Student.");
    }

    @Override
    public void login() {
        System.out.println(name + " logged in as Undergraduate Student.");
    }

    @Override
    public String getRole() {
        return "Undergraduate Student";
    }

    @Override
    public void displayDashboard() {
        System.out.println("\n--- Undergraduate Student Dashboard ---");
        System.out.println("Name: " + name + ", GPA: " + gpa);
        viewCourses();
    }
}