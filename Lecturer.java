public class Lecturer extends Faculty {
    public Lecturer(String name, String id, String email, String phone, double salary, String department) {
        super(name, id, email, phone, salary, department);
    }

    @Override
    public void register() {
        System.out.println(name + " registered as Lecturer in " + department);
    }

    @Override
    public void login() {
        System.out.println(name + " logged in as Lecturer.");
    }

    @Override
    public String getRole() { return "Lecturer"; }

    @Override
    public void displayDashboard() {
        System.out.println("\n--- Lecturer Dashboard ---");
        System.out.println("Name: " + name + ", Department: " + department + ", Salary: " + salary);
        viewCourses();
    }
}
