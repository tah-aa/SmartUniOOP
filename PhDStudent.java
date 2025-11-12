class PhDStudent extends Student {
    private String dissertationTopic;
    private String advisor;

    public PhDStudent(String name, String id, String email, String phone, double gpa, String advisor, String dissertationTopic) {
        super(name, id, email, phone, gpa);
        this.advisor = advisor;
        this.dissertationTopic = dissertationTopic;
    }

    @Override
    public void register() {
        System.out.println(name + " registered as a PhD Student. Dissertation: " + dissertationTopic);
    }

    @Override
    public void login() {
        System.out.println(name + " logged in as PhD Student.");
    }

    @Override
    public String getRole() {
        return "PhD Student";
    }

    @Override
    public void displayDashboard() {
        System.out.println("\n--- PhD Student Dashboard ---");
        System.out.println("Name: " + name + ", GPA: " + gpa + ", Advisor: " + advisor + ", Dissertation: " + dissertationTopic);
        viewCourses();
    }
}