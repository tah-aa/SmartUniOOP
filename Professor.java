public class Professor extends Faculty {
    public Professor(String name, String id, String email, String phone, double salary, String department) {
        super(name, id, email, phone, salary, department);
    }

    @Override
    public void register() {
        System.out.println(name + " registered as Professor in " + department);
    }

    @Override
    public void login() {
        System.out.println(name + " logged in as Professor.");
    }

    @Override
    public String getRole() { return "Professor"; }

    @Override
    public void displayDashboard() {
        System.out.println("\n--- Professor Dashboard ---");
        System.out.println("Name: " + name + ", Department: " + department + ", Salary: " + salary);
        viewCourses();
    }
}

