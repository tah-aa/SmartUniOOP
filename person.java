import java.util.Scanner;

abstract class Person {
    protected String name;
    protected String id;
    protected String email;
    private String phone;
    protected static final Scanner sc = new Scanner(System.in);

    public Person(String name, String id, String email, String phone) {
        this.name = name;
        this.id = id;
        this.email = email;
        setPhone(phone);
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        while (phone == null || !phone.matches("\\d{10}")) {
            System.out.print("Enter a valid 10-digit phone number: ");
            phone = sc.nextLine();
        }
        this.phone = phone;
    }

    public void displayProfile() {
        System.out.println("\n--- Profile ---");
        System.out.println("Name: " + name);
        System.out.println("ID: " + id);
        System.out.println("Email: " + email);
        System.out.println("Phone: " + phone);
    }

    // Abstract methods for polymorphism
    public abstract void register();
    public abstract void login();
    public abstract String getRole();
    public abstract void displayDashboard();
    public abstract double calculateFees();
    public abstract String getPermissions();
}
