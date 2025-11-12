abstract class Staff extends Person {
    protected String position;
    protected double salary;

    public Staff(String name, String id, String email, String phone, String position, double salary) {
        super(name, id, email, phone);
        this.position = position;
        this.salary = salary;
    }

    @Override
    public double calculateFees() { return salary; }

    @Override
    public String getPermissions() { return "Access: Staff Portal, Payroll System"; }

    @Override
    public void displayDashboard() {
        System.out.println("\n--- Staff Dashboard ---");
        System.out.println("Name: " + name + ", Position: " + position + ", Salary: " + salary);
    }
}
