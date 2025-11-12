class AssistantProfessor extends Faculty {
    public AssistantProfessor(String name, String id, String email, String phone, double salary, String department) {
        super(name, id, email, phone, salary, department);
    }

    @Override
    public void register() {
        System.out.println(name + " registered as Assistant Professor in " + department);
    }

    @Override
    public void login() {
        System.out.println(name + " logged in as Assistant Professor.");
    }

    @Override
    public String getRole() { return "Assistant Professor"; }

    @Override
    public void displayDashboard() {
        System.out.println("\n--- Assistant Professor Dashboard ---");
        System.out.println("Name: " + name + ", Department: " + department + ", Salary: " + salary);
        viewCourses();
    }
}
