class GraduateStudent extends Student {
    private String advisor;

    public GraduateStudent(String name, String id, String email, String phone, double gpa, String advisor) {
        super(name, id, email, phone, gpa);
        this.advisor = advisor;
    }

    @Override
    public void register() {
        System.out.println(name + " registered as a Graduate Student under advisor " + advisor);
    }

    @Override
    public void login() {
        System.out.println(name + " logged in as Graduate Student.");
    }

    @Override
    public String getRole() {
        return "Graduate Student";
    }

    @Override
    public void displayDashboard() {
        System.out.println("\n--- Graduate Student Dashboard ---");
        System.out.println("Name: " + name + ", GPA: " + gpa + ", Advisor: " + advisor);
        viewCourses();
    }
}